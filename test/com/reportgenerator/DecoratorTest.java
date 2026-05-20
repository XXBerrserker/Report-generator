package com.reportgenerator;

import com.reportgenerator.composite.Report;
import com.reportgenerator.composite.Text;
import com.reportgenerator.decorator.HeaderDecorator;
import com.reportgenerator.decorator.PaginationDecorator;
import com.reportgenerator.decorator.WatermarkDecorator;

import java.time.LocalDate;

public class DecoratorTest {

    public static void main(String[] args) {
        testHeaderDecorator();
        testWatermarkDecorator();
        testPaginationDecorator();
        testStackedDecorators();
        System.out.println("DecoratorTest: ALL PASSED");
    }

    private static Report buildReport() {
        Report report = new Report("TestReport");
        report.add(new Text("Note", "Some content"));
        return report;
    }

    private static void testHeaderDecorator() {
        HeaderDecorator decorated = new HeaderDecorator(
                buildReport(), "Ivanov", LocalDate.of(2024, 1, 15));
        String rendered = decorated.render();
        assertTrue(rendered.contains("Ivanov"), "Author missing in header");
        assertTrue(rendered.contains("2024-01-15"), "Date missing in header");
        assertTrue(rendered.contains("TestReport"), "Report name missing");
    }

    private static void testWatermarkDecorator() {
        WatermarkDecorator decorated = new WatermarkDecorator(buildReport());
        String rendered = decorated.render();
        assertTrue(rendered.contains("CONFIDENTIAL"), "Watermark text missing");

        WatermarkDecorator custom = new WatermarkDecorator(buildReport(), "DRAFT");
        assertTrue(custom.render().contains("DRAFT"), "Custom watermark missing");
    }

    private static void testPaginationDecorator() {
        PaginationDecorator decorated = new PaginationDecorator(buildReport());
        String rendered = decorated.render();
        assertTrue(rendered.contains("Page"), "Pagination marker missing");
    }

    private static void testStackedDecorators() {
        Report report = buildReport();
        WatermarkDecorator wm = new WatermarkDecorator(report);
        HeaderDecorator hd = new HeaderDecorator(wm, "Author", LocalDate.now());
        PaginationDecorator pg = new PaginationDecorator(hd);

        String rendered = pg.render();
        assertTrue(rendered.contains("CONFIDENTIAL"), "Watermark missing in stack");
        assertTrue(rendered.contains("Author"), "Header missing in stack");
        assertTrue(rendered.contains("Page"), "Pagination missing in stack");
        assertEquals("TestReport", pg.getName());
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
