package com.reportgenerator.validator;

import com.reportgenerator.entity.ReportData;
import com.reportgenerator.exception.ValidationException;

public class ReportDataValidator {

    public void validate(ReportData data) throws ValidationException {
        if (data == null) {
            throw new ValidationException("ReportData must not be null");
        }
        if (data.getId() <= 0) {
            throw new ValidationException("ReportData id must be positive, got: " + data.getId());
        }
        if (data.getTitle() == null || data.getTitle().trim().isEmpty()) {
            throw new ValidationException("ReportData title must not be empty");
        }
        if (data.getAuthor() == null || data.getAuthor().trim().isEmpty()) {
            throw new ValidationException("ReportData author must not be empty");
        }
        if (data.getCreationDate() == null) {
            throw new ValidationException("ReportData creationDate must not be null");
        }
    }
}
