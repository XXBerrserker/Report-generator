package com.reportgenerator.proxy;

import com.reportgenerator.entity.SectionData;
import com.reportgenerator.exception.DataLoadException;

import java.util.List;

public interface ReportDataLoader {

    List<SectionData> loadSections(int reportId) throws DataLoadException;
}
