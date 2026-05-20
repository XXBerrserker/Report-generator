package com.reportgenerator.validator;

import com.reportgenerator.entity.SectionData;
import com.reportgenerator.exception.ValidationException;

public class SectionDataValidator {

    public void validate(SectionData data) throws ValidationException {
        if (data == null) {
            throw new ValidationException("SectionData must not be null");
        }
        if (data.getId() <= 0) {
            throw new ValidationException("SectionData id must be positive, got: " + data.getId());
        }
        if (data.getReportId() <= 0) {
            throw new ValidationException("SectionData reportId must be positive, got: " + data.getReportId());
        }
        if (data.getTitle() == null || data.getTitle().trim().isEmpty()) {
            throw new ValidationException("SectionData title must not be empty");
        }
        if (data.getType() == null) {
            throw new ValidationException("SectionData type must not be null");
        }
        if (data.getContent() == null) {
            throw new ValidationException("SectionData content must not be null");
        }
    }
}
