package com.reportgenerator;

import com.reportgenerator.composite.Chart;
import com.reportgenerator.composite.Report;
import com.reportgenerator.composite.Section;
import com.reportgenerator.composite.Table;
import com.reportgenerator.composite.Text;

public class CompositeTest {

    public static void main(String[] args) {
        testReportRenderContainsSections();
        testSectionRenderContainsElements();
        testLeafRenderFormats();
        testRemoveComponent();
        System.out.println("CompositeTest: ALL PASSED");
    }

    private static void testReportRenderContainsSections() {
        Report report = new Report("TestReport");
        Section sec = new Section("Intro");
        sec.add(new Text("Note", "Hello"));
        report.add(sec);

        String rendered = report.render();
        assertTrue(rendered.contains("TestReport"), "Report name missing");
        assertTrue(rendered.contains("Intro"), "Section name missing");
        assertTrue(rendered.contains("Hello"), "Text content missing");
    }

    private static void testSectionRenderContainsElements() {
        Section section = new Section("Data");
        section.add(new Table("T1", "col1|col2"));
        section.add(new Chart("C1", "x:1 y:2"));
        section.add(new Text("P1", "some text"));

        String rendered = section.render();
        assertTrue(rendered.contains("TABLE"), "TABLE label missing");
        assertTrue(rendered.contains("CHART"), "CHART label missing");
        assertTrue(rendered.contains("TEXT"), "TEXT label missing");
    }

    private static void testLeafRenderFormats() {
        Table table = new Table("Sales", "100");
        Chart chart = new Chart("Growth", "Q1:10");
        Text text = new Text("Comment", "Good result");

        assertTrue(table.render().contains("[TABLE:"), "Table format wrong");
        assertTrue(chart.render().contains("[CHART:"), "Chart format wrong");
        assertTrue(text.render().contains("[TEXT:"), "Text format wrong");
    }

    private static void testRemoveComponent() {
        Report report = new Report("R");
        Section sec = new Section("S");
        report.add(sec);
        report.remove(sec);
        assertTrue(!report.render().contains("S"), "Section should be removed");
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("FAIL: " + message);
        }
    }
}
