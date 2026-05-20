package com.reportgenerator.strategy;

import com.reportgenerator.composite.ReportComponent;
import com.reportgenerator.exception.ExportException;

public interface ExportStrategy {

    String export(ReportComponent report) throws ExportException;

    String getFormatName();
}
