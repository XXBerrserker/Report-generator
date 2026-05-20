package com.reportgenerator;

import com.reportgenerator.cache.ReportCache;
import com.reportgenerator.composite.Report;
import com.reportgenerator.composite.Text;
import com.reportgenerator.entity.ReportData;
import com.reportgenerator.entity.SectionData;
import com.reportgenerator.entity.SectionType;
import com.reportgenerator.exception.DataLoadException;
import com.reportgenerator.exception.ExportException;
import com.reportgenerator.proxy.ReportDataLoader;
import com.reportgenerator.strategy.HtmlExportStrategy;
import com.reportgenerator.template.StandardReportGenerator;
import com.reportgenerator.template.SummaryReportGenerator;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class TemplateMethodTest {

    public static void main(String[] args) throws ExportException, DataLoadException {
        testStandardGeneratorProducesOutput();
        testSummaryGeneratorProducesSummary();
        testCacheHitSkipsRegeneration();
        System.out.println("TemplateMethodTest: ALL PASSED");
    }

    private static Map<Integer, ReportData> buildReportMap() {
        Map<Integer, ReportData> map = new HashMap<>();
        map.put(1, new ReportData(1, "Test Report", "Author", LocalDate.now()));
        return map;
    }

    private static ReportDataLoader buildLoader() {
        return reportId -> Arrays.asList(
                new SectionData(1, reportId, "Section A", SectionType.TEXT, "Some text")
        );
    }

    private static void testStandardGeneratorProducesOutput() throws ExportException {
        StandardReportGenerator gen = new StandardReportGenerator(
                new HtmlExportStrategy(),
                new ReportCache(),
                buildReportMap(),
                buildLoader());
        String result = gen.generate(1);
        assertTrue(result.contains("<html>"), "HTML output expected");
        assertTrue(result.contains("Test Report"), "Report title expected");
    }

    private static void testSummaryGeneratorProducesSummary() throws ExportException {
        SummaryReportGenerator gen = new SummaryReportGenerator(
                new HtmlExportStrategy(),
                new ReportCache(),
                buildReportMap(),
                buildLoader());
        String result = gen.generate(1);
        assertTrue(result.contains("SUMMARY"), "SUMMARY keyword expected");
        assertTrue(result.contains("Total sections"), "Sections count expected");
    }

    private static void testCacheHitSkipsRegeneration() throws ExportException {
        ReportCache cache = new ReportCache();
        int[] formatCount = {0};

        ReportDataLoader countingLoader = reportId -> {
            formatCount[0]++;
            return Arrays.asList(new SectionData(1, reportId, "S", SectionType.TEXT, "t"));
        };

        StandardReportGenerator gen = new StandardReportGenerator(
                new HtmlExportStrategy(), cache, buildReportMap(), countingLoader);

        gen.generate(1);
        int afterFirst = formatCount[0];
        gen.generate(1);
        assertTrue(formatCount[0] == afterFirst,
                "Loader should not be called again on cache hit");
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("FAIL: " + message);
        }
    }
}
