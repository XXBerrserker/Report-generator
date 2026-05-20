package com.reportgenerator.strategy;

import com.reportgenerator.composite.ReportComponent;
import com.reportgenerator.exception.ExportException;

public class PdfExportStrategy implements ExportStrategy {

    @Override
    public String export(ReportComponent report) throws ExportException {
        if (report == null) {
            throw new ExportException("Report component must not be null");
        }
        String content = report.render();
        return "%%PDF-1.4\n"
                + "%%============================\n"
                + "%% Document: " + report.getName() + "\n"
                + "%%============================\n"
                + content
                + "\n%%EOF";
    }

    @Override
    public String getFormatName() {
        return "PDF";
    }
}
