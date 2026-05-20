package com.reportgenerator.entity;

import java.util.ArrayList;
import java.util.List;

public class ReportConfig {

    private final int reportId;
    private final ExportFormat exportFormat;
    private final List<String> decorators;

    public ReportConfig(int reportId, ExportFormat exportFormat, List<String> decorators) {
        this.reportId = reportId;
        this.exportFormat = exportFormat;
        this.decorators = new ArrayList<>(decorators);
    }

    public int getReportId() {
        return reportId;
    }

    public ExportFormat getExportFormat() {
        return exportFormat;
    }

    public List<String> getDecorators() {
        return new ArrayList<>(decorators);
    }

    @Override
    public String toString() {
        return "ReportConfig{"
                + "reportId=" + reportId
                + ", exportFormat=" + exportFormat
                + ", decorators=" + decorators
                + '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ReportConfig other = (ReportConfig) obj;
        return reportId == other.reportId
                && exportFormat == other.exportFormat
                && decorators.equals(other.decorators);
    }

    @Override
    public int hashCode() {
        int result = reportId;
        result = 31 * result + exportFormat.hashCode();
        result = 31 * result + decorators.hashCode();
        return result;
    }
}
