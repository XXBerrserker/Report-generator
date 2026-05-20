package com.reportgenerator;

import com.reportgenerator.entity.ExportFormat;
import com.reportgenerator.entity.ReportConfig;
import com.reportgenerator.entity.ReportData;
import com.reportgenerator.entity.SectionData;
import com.reportgenerator.entity.SectionType;
import com.reportgenerator.exception.ValidationException;
import com.reportgenerator.validator.ReportConfigValidator;
import com.reportgenerator.validator.ReportDataValidator;
import com.reportgenerator.validator.SectionDataValidator;

import java.time.LocalDate;
import java.util.ArrayList;

public class ValidatorTest {

    public static void main(String[] args) throws ValidationException {
        testValidReportData();
        testInvalidReportDataId();
        testInvalidReportDataTitle();
        testValidSectionData();
        testInvalidSectionType();
        testValidReportConfig();
        testInvalidReportConfigFormat();
        System.out.println("ValidatorTest: ALL PASSED");
    }

    private static void testValidReportData() throws ValidationException {
        ReportData data = new ReportData(1, "Title", "Author", LocalDate.now());
        new ReportDataValidator().validate(data);
    }

    private static void testInvalidReportDataId() {
        ReportData data = new ReportData(-1, "Title", "Author", LocalDate.now());
        assertThrowsValidation(() -> new ReportDataValidator().validate(data),
                "Should reject negative id");
    }

    private static void testInvalidReportDataTitle() {
        ReportData data = new ReportData(1, "  ", "Author", LocalDate.now());
        assertThrowsValidation(() -> new ReportDataValidator().validate(data),
                "Should reject blank title");
    }

    private static void testValidSectionData() throws ValidationException {
        SectionData data = new SectionData(1, 1, "Title", SectionType.TEXT, "content");
        new SectionDataValidator().validate(data);
    }

    private static void testInvalidSectionType() {
        SectionData data = new SectionData(1, 1, "Title", null, "content");
        assertThrowsValidation(() -> new SectionDataValidator().validate(data),
                "Should reject null type");
    }

    private static void testValidReportConfig() throws ValidationException {
        ReportConfig config = new ReportConfig(1, ExportFormat.HTML, new ArrayList<>());
        new ReportConfigValidator().validate(config);
    }

    private static void testInvalidReportConfigFormat() {
        ReportConfig config = new ReportConfig(1, null, new ArrayList<>());
        assertThrowsValidation(() -> new ReportConfigValidator().validate(config),
                "Should reject null format");
    }

    @FunctionalInterface
    interface ThrowingRunnable {
        void run() throws ValidationException;
    }

    private static void assertThrowsValidation(ThrowingRunnable runnable, String message) {
        try {
            runnable.run();
            throw new AssertionError("FAIL: " + message + " — no exception thrown");
        } catch (ValidationException e) {
            // expected
        }
    }
}
