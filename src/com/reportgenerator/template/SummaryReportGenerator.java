package com.reportgenerator.template;

import com.reportgenerator.cache.ReportCache;
import com.reportgenerator.composite.Report;
import com.reportgenerator.composite.Text;
import com.reportgenerator.entity.ReportData;
import com.reportgenerator.entity.SectionData;
import com.reportgenerator.exception.DataLoadException;
import com.reportgenerator.exception.ExportException;
import com.reportgenerator.proxy.ReportDataLoader;
import com.reportgenerator.strategy.ExportStrategy;

import java.util.List;
import java.util.Map;

public class SummaryReportGenerator extends ReportGenerator {

    private final Map<Integer, ReportData> reportDataMap;
    private final ReportDataLoader dataLoader;
    private List<SectionData> loadedSections;
    private ReportData currentReportData;

    public SummaryReportGenerator(ExportStrategy strategy,
                                  ReportCache cache,
                                  Map<Integer, ReportData> reportDataMap,
                                  ReportDataLoader dataLoader) {
        super(strategy, cache);
        this.reportDataMap = reportDataMap;
        this.dataLoader = dataLoader;
    }

    @Override
    protected void prepareData(int reportId) throws ExportException {
        currentReportData = reportDataMap.get(reportId);
        if (currentReportData == null) {
            throw new ExportException("No ReportData found for id=" + reportId);
        }
        try {
            loadedSections = dataLoader.loadSections(reportId);
        } catch (DataLoadException e) {
            throw new ExportException("Failed to load sections for report " + reportId, e);
        }
    }

    @Override
    protected void format() {
        Report report = new Report("[SUMMARY] " + currentReportData.getTitle());
        StringBuilder summary = new StringBuilder();
        summary.append("Total sections: ").append(loadedSections.size()).append("\n");
        for (SectionData section : loadedSections) {
            summary.append("  - ").append(section.getTitle())
                    .append(" [").append(section.getType()).append("]\n");
        }
        report.add(new Text("Summary", summary.toString()));
        builtReport = report;
    }
}
