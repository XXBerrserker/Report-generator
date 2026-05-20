package com.reportgenerator.reader;

import com.reportgenerator.entity.ExportFormat;
import com.reportgenerator.entity.ReportConfig;
import com.reportgenerator.entity.ReportData;
import com.reportgenerator.entity.SectionData;
import com.reportgenerator.entity.SectionType;
import com.reportgenerator.exception.DataLoadException;
import com.reportgenerator.exception.InvalidDataException;
import com.reportgenerator.validator.ReportConfigValidator;
import com.reportgenerator.validator.ReportDataValidator;
import com.reportgenerator.validator.SectionDataValidator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class ReportDataReader {

    private final ReportDataValidator reportValidator = new ReportDataValidator();
    private final SectionDataValidator sectionValidator = new SectionDataValidator();
    private final ReportConfigValidator configValidator = new ReportConfigValidator();

    public List<ReportData> readReports(Path path) throws DataLoadException {
        List<ReportData> result = new ArrayList<>();
        try (Stream<String> lines = Files.lines(path)) {
            lines.forEach(line -> {
                try {
                    result.add(parseReportData(line));
                } catch (InvalidDataException e) {
                    System.err.println("[SKIP] Invalid report line: \"" + line + "\" -> " + e.getMessage());
                }
            });
        } catch (IOException e) {
            throw new DataLoadException("Cannot read reports file: " + path, e);
        }
        return result;
    }

    public List<SectionData> readSections(Path path) throws DataLoadException {
        List<SectionData> result = new ArrayList<>();
        try (Stream<String> lines = Files.lines(path)) {
            lines.forEach(line -> {
                try {
                    result.add(parseSectionData(line));
                } catch (InvalidDataException e) {
                    System.err.println("[SKIP] Invalid section line: \"" + line + "\" -> " + e.getMessage());
                }
            });
        } catch (IOException e) {
            throw new DataLoadException("Cannot read sections file: " + path, e);
        }
        return result;
    }

    public List<ReportConfig> readConfigs(Path path) throws DataLoadException {
        List<ReportConfig> result = new ArrayList<>();
        try (Stream<String> lines = Files.lines(path)) {
            lines.forEach(line -> {
                try {
                    result.add(parseReportConfig(line));
                } catch (InvalidDataException e) {
                    System.err.println("[SKIP] Invalid config line: \"" + line + "\" -> " + e.getMessage());
                }
            });
        } catch (IOException e) {
            throw new DataLoadException("Cannot read configs file: " + path, e);
        }
        return result;
    }

    private ReportData parseReportData(String line) throws InvalidDataException {
        String[] parts = splitLine(line, 4);
        try {
            int id = parseInt(parts[0], "id");
            String title = parts[1].trim();
            String author = parts[2].trim();
            LocalDate date = parseDate(parts[3].trim());
            ReportData data = new ReportData(id, title, author, date);
            reportValidator.validate(data);
            return data;
        } catch (Exception e) {
            throw new InvalidDataException("Failed to parse ReportData: " + e.getMessage(), e);
        }
    }

    private SectionData parseSectionData(String line) throws InvalidDataException {
        String[] parts = splitLine(line, 5);
        try {
            int id = parseInt(parts[0], "id");
            int reportId = parseInt(parts[1], "reportId");
            String title = parts[2].trim();
            SectionType type = parseSectionType(parts[3].trim());
            String content = parts[4].trim();
            SectionData data = new SectionData(id, reportId, title, type, content);
            sectionValidator.validate(data);
            return data;
        } catch (Exception e) {
            throw new InvalidDataException("Failed to parse SectionData: " + e.getMessage(), e);
        }
    }

    private ReportConfig parseReportConfig(String line) throws InvalidDataException {
        String[] parts = splitLine(line, 3);
        try {
            int reportId = parseInt(parts[0], "reportId");
            ExportFormat format = parseExportFormat(parts[1].trim());
            List<String> decorators = parseDecorators(parts[2].trim());
            ReportConfig config = new ReportConfig(reportId, format, decorators);
            configValidator.validate(config);
            return config;
        } catch (Exception e) {
            throw new InvalidDataException("Failed to parse ReportConfig: " + e.getMessage(), e);
        }
    }

    private String[] splitLine(String line, int expectedParts) throws InvalidDataException {
        if (line == null || line.trim().isEmpty()) {
            throw new InvalidDataException("Line is empty");
        }
        String[] parts = line.split(";", -1);
        if (parts.length < expectedParts) {
            throw new InvalidDataException("Expected " + expectedParts + " fields, got " + parts.length);
        }
        return parts;
    }

    private int parseInt(String value, String field) throws InvalidDataException {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new InvalidDataException("Field '" + field + "' is not a valid integer: " + value);
        }
    }

    private LocalDate parseDate(String value) throws InvalidDataException {
        try {
            return LocalDate.parse(value);
        } catch (DateTimeParseException e) {
            throw new InvalidDataException("Invalid date format (expected yyyy-MM-dd): " + value);
        }
    }

    private SectionType parseSectionType(String value) throws InvalidDataException {
        try {
            return SectionType.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidDataException("Unknown SectionType: " + value);
        }
    }

    private ExportFormat parseExportFormat(String value) throws InvalidDataException {
        try {
            return ExportFormat.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidDataException("Unknown ExportFormat: " + value);
        }
    }

    private List<String> parseDecorators(String value) {
        if (value.isEmpty()) {
            return new ArrayList<>();
        }
        return Arrays.asList(value.split(","));
    }
}
