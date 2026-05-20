package com.reportgenerator.validator;

import com.reportgenerator.entity.ReportConfig;
import com.reportgenerator.exception.ValidationException;

public class ReportConfigValidator {

    public void validate(ReportConfig config) throws ValidationException {
        if (config == null) {
            throw new ValidationException("ReportConfig must not be null");
        }
        if (config.getReportId() <= 0) {
            throw new ValidationException("ReportConfig reportId must be positive, got: " + config.getReportId());
        }
        if (config.getExportFormat() == null) {
            throw new ValidationException("ReportConfig exportFormat must not be null");
        }
        if (config.getDecorators() == null) {
            throw new ValidationException("ReportConfig decorators list must not be null");
        }
    }
}
