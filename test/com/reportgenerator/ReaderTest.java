package com.reportgenerator;

import com.reportgenerator.entity.ReportData;
import com.reportgenerator.entity.SectionData;
import com.reportgenerator.exception.DataLoadException;
import com.reportgenerator.reader.ReportDataReader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public class ReaderTest {

    public static void main(String[] args) throws DataLoadException, IOException {
        testValidLinesAreParsed();
        testInvalidLinesAreSkipped();
        testMixedFileProducesOnlyValid();
        System.out.println("ReaderTest: ALL PASSED");
    }

    private static void testValidLinesAreParsed() throws DataLoadException, IOException {
        Path tmp = createTempFile(
                "1;Valid Report;Author;2024-03-01"
        );
        List<ReportData> result = new ReportDataReader().readReports(tmp);
        assertEquals(1, result.size(), "Should parse 1 valid line");
        assertEquals("Valid Report", result.get(0).getTitle(), "Title mismatch");
        Files.delete(tmp);
    }

    private static void testInvalidLinesAreSkipped() throws DataLoadException, IOException {
        Path tmp = createTempFile(
                "INVALID",
                "also_no_semicolons"
        );
        List<ReportData> result = new ReportDataReader().readReports(tmp);
        assertEquals(0, result.size(), "Invalid lines should be skipped");
        Files.delete(tmp);
    }

    private static void testMixedFileProducesOnlyValid() throws DataLoadException, IOException {
        Path tmp = createTempFile(
                "1;First;Ivanov;2024-01-01",
                "BROKEN_LINE",
                "-5;Bad id;Someone;2024-01-01",
                "2;Second;Petrov;2024-06-15"
        );
        List<ReportData> result = new ReportDataReader().readReports(tmp);
        assertEquals(2, result.size(), "Should parse exactly 2 valid lines");
        Files.delete(tmp);
    }

    private static Path createTempFile(String... lines) throws IOException {
        Path tmp = Files.createTempFile("reader_test_", ".txt");
        Files.write(tmp, Arrays.asList(lines));
        return tmp;
    }

    private static void assertEquals(int expected, int actual, String message) {
        if (expected != actual) {
            throw new AssertionError("FAIL: " + message + " [expected=" + expected + ", actual=" + actual + "]");
        }
    }

    private static void assertEquals(String expected, String actual, String message) {
        if (!expected.equals(actual)) {
            throw new AssertionError("FAIL: " + message + " [expected=" + expected + ", actual=" + actual + "]");
        }
    }
}
