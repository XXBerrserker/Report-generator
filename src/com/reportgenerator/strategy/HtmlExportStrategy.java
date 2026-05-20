package com.reportgenerator.strategy;

import com.reportgenerator.composite.ReportComponent;
import com.reportgenerator.exception.ExportException;

public class HtmlExportStrategy implements ExportStrategy {

    @Override
    public String export(ReportComponent report) throws ExportException {
        if (report == null) {
            throw new ExportException("Report component must not be null");
        }
        String content = report.render()
                .replace("===", "<h1>")
                .replace("[SECTION:", "<h2>")
                .replace("[TABLE:", "<table><caption>")
                .replace("[CHART:", "<figure><figcaption>")
                .replace("[TEXT:", "<p>");
        return "<!DOCTYPE html>\n<html>\n<body>\n" + content + "\n</body>\n</html>";
    }

    @Override
    public String getFormatName() {
        return "HTML";
    }
}
