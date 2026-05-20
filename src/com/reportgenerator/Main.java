package com.reportgenerator;

import com.reportgenerator.cache.ReportCache;
import com.reportgenerator.composite.ReportComponent;
import com.reportgenerator.decorator.HeaderDecorator;
import com.reportgenerator.decorator.PaginationDecorator;
import com.reportgenerator.decorator.WatermarkDecorator;
import com.reportgenerator.entity.ReportConfig;
import com.reportgenerator.entity.ReportData;
import com.reportgenerator.exception.DataLoadException;
import com.reportgenerator.exception.ExportException;
import com.reportgenerator.proxy.LazyReportDataProxy;
import com.reportgenerator.reader.ReportDataReader;
import com.reportgenerator.strategy.ExcelExportStrategy;
import com.reportgenerator.strategy.ExportStrategy;
import com.reportgenerator.strategy.HtmlExportStrategy;
import com.reportgenerator.strategy.PdfExportStrategy;
import com.reportgenerator.template.StandardReportGenerator;
import com.reportgenerator.template.SummaryReportGenerator;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        Path dataDir = Paths.get("data");
        Path reportsFile = dataDir.resolve("reports.txt");
        Path sectionsFile = dataDir.resolve("sections.txt");
        Path configsFile = dataDir.resolve("configs.txt");

        ReportDataReader reader = new ReportDataReader();
        ReportCache cache = new ReportCache();

        List<ReportData> reportDataList;
        List<ReportConfig> configList;

        try {
            System.out.println("=== Loading data files ===");
            reportDataList = reader.readReports(reportsFile);
            configList = reader.readConfigs(configsFile);
        } catch (DataLoadException e) {
            System.err.println("Fatal: could not load data: " + e.getMessage());
            return;
        }

        Map<Integer, ReportData> reportDataMap = new HashMap<>();
        for (ReportData rd : reportDataList) {
            reportDataMap.put(rd.getId(), rd);
        }

        LazyReportDataProxy proxy = new LazyReportDataProxy(sectionsFile);

        System.out.println("\n=== Loaded reports: " + reportDataList.size() + " ===");
        for (ReportData rd : reportDataList) {
            System.out.println("  " + rd);
        }

        System.out.println("\n=== Generating reports ===\n");

        for (ReportConfig config : configList) {
            ReportData reportData = reportDataMap.get(config.getReportId());
            if (reportData == null) {
                System.err.println("[SKIP] No ReportData for config: " + config);
                continue;
            }

            ExportStrategy strategy = resolveStrategy(config.getExportFormat().name());
            StandardReportGenerator generator = new StandardReportGenerator(
                    strategy, cache, reportDataMap, proxy);

            try {
                String raw = generator.generate(config.getReportId());

                ReportComponent component = buildDecoratedComponent(
                        config, reportData, proxy, cache, reportDataMap, strategy);
                String decorated = strategy.export(applyDecorators(component, config, reportData));

                System.out.println("--- " + reportData.getTitle() + " [" + strategy.getFormatName() + "] ---");
                System.out.println(decorated);
                System.out.println();
            } catch (ExportException e) {
                System.err.println("[ERROR] Report #" + config.getReportId() + ": " + e.getMessage());
            }
        }

        System.out.println("\n=== Summary report (SummaryReportGenerator) ===\n");
        if (!reportDataList.isEmpty()) {
            ReportData first = reportDataList.get(0);
            SummaryReportGenerator summaryGen = new SummaryReportGenerator(
                    new HtmlExportStrategy(), cache, reportDataMap, proxy);
            try {
                System.out.println(summaryGen.generate(first.getId()));
            } catch (ExportException e) {
                System.err.println("[ERROR] Summary: " + e.getMessage());
            }
        }

        System.out.println("\n=== Cache hit demo (repeat report #1) ===");
        if (!configList.isEmpty()) {
            ReportConfig first = configList.get(0);
            StandardReportGenerator gen2 = new StandardReportGenerator(
                    resolveStrategy(first.getExportFormat().name()),
                    cache, reportDataMap, proxy);
            try {
                gen2.generate(first.getReportId());
            } catch (ExportException e) {
                System.err.println("[ERROR] " + e.getMessage());
            }
        }
    }

    private static ReportComponent buildDecoratedComponent(
            ReportConfig config,
            ReportData reportData,
            LazyReportDataProxy proxy,
            ReportCache cache,
            Map<Integer, ReportData> reportDataMap,
            ExportStrategy strategy) throws ExportException {

        StandardReportGenerator gen = new StandardReportGenerator(
                strategy, new ReportCache(), reportDataMap, proxy);
        gen.generate(config.getReportId());
        return gen.builtReport;
    }

    private static ReportComponent applyDecorators(
            ReportComponent component,
            ReportConfig config,
            ReportData reportData) {

        ReportComponent result = component;
        for (String decorator : config.getDecorators()) {
            switch (decorator.trim().toUpperCase()) {
                case "HEADER":
                    result = new HeaderDecorator(result, reportData.getAuthor(),
                            reportData.getCreationDate());
                    break;
                case "WATERMARK":
                    result = new WatermarkDecorator(result);
                    break;
                case "PAGINATION":
                    result = new PaginationDecorator(result);
                    break;
                default:
                    System.err.println("[WARN] Unknown decorator: " + decorator);
                    break;
            }
        }
        return result;
    }

    private static ExportStrategy resolveStrategy(String format) {
        switch (format.toUpperCase()) {
            case "PDF":
                return new PdfExportStrategy();
            case "EXCEL":
                return new ExcelExportStrategy();
            case "HTML":
            default:
                return new HtmlExportStrategy();
        }
    }
}
