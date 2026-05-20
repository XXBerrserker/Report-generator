package com.reportgenerator;

import com.reportgenerator.composite.Report;
import com.reportgenerator.composite.Text;
import com.reportgenerator.exception.ExportException;
import com.reportgenerator.strategy.ExcelExportStrategy;
import com.reportgenerator.strategy.HtmlExportStrategy;
import com.reportgenerator.strategy.PdfExportStrategy;

public class StrategyTest {

    public static void main(String[] args) throws ExportException {
        testHtmlExport();
        testPdfExport();
        testExcelExport();
        testExportNullThrows();
        System.out.println("StrategyTest: ALL PASSED");
    }

    private static void testHtmlExport() throws ExportException {
        Report report = new Report("HtmlReport");
        report.add(new Text("t", "content"));
        String result = new HtmlExportStrategy().export(report);
        assertTrue(result.contains("<html>"), "HTML tag missing");
        assertTrue(result.contains("</html>"), "Closing HTML tag missing");
        assertEquals("HTML", new HtmlExportStrategy().getFormatName());
    }

    private static void testPdfExport() throws ExportException {
        Report report = new Report("PdfReport");
        report.add(new Text("t", "content"));
        String result = new PdfExportStrategy().export(report);
        assertTrue(result.contains("%%PDF"), "PDF header missing");
        assertTrue(result.contains("%%EOF"), "PDF footer missing");
        assertEquals("PDF", new PdfExportStrategy().getFormatName());
    }

    private static void testExcelExport() throws ExportException {
        Report report = new Report("ExcelReport");
        report.add(new Text("t", "content"));
        String result = new ExcelExportStrategy().export(report);
        assertTrue(result.contains("EXCEL WORKBOOK"), "Excel header missing");
        assertEquals("EXCEL", new ExcelExportStrategy().getFormatName());
    }

    private static void testExportNullThrows() {
        try {
            new HtmlExportStrategy().export(null);
            throw new AssertionError("FAIL: should throw ExportException for null");
        } catch (ExportException e) {
            // expected
        }
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("FAIL: " + message);
        }
    }

    private static void assertEquals(String expected, String actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("FAIL: expected=" + expected + ", actual=" + actual);
        }
    }
}
