package com.reportgenerator.strategy;

import com.reportgenerator.composite.ReportComponent;
import com.reportgenerator.exception.ExportException;

public class ExcelExportStrategy implements ExportStrategy {

    @Override
    public String export(ReportComponent report) throws ExportException {
        if (report == null) {
            throw new ExportException("Report component must not be null");
        }
        String content = report.render();
        StringBuilder sb = new StringBuilder();
        sb.append("+--------------------------------------------------+\n");
        sb.append("| EXCEL WORKBOOK: ").append(report.getName()).append("\n");
        sb.append("+--------------------------------------------------+\n");
        for (String line : content.split("\n")) {
            sb.append("| ").append(line).append("\n");
        }
        sb.append("+--------------------------------------------------+");
        return sb.toString();
    }

    @Override
    public String getFormatName() {
        return "EXCEL";
    }
}
