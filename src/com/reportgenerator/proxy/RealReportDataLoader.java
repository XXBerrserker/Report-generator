package com.reportgenerator.proxy;

import com.reportgenerator.entity.SectionData;
import com.reportgenerator.exception.DataLoadException;
import com.reportgenerator.reader.ReportDataReader;

import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

public class RealReportDataLoader implements ReportDataLoader {

    private final Path sectionsPath;
    private final ReportDataReader reader = new ReportDataReader();

    public RealReportDataLoader(Path sectionsPath) {
        this.sectionsPath = sectionsPath;
    }

    @Override
    public List<SectionData> loadSections(int reportId) throws DataLoadException {
        List<SectionData> all = reader.readSections(sectionsPath);
        return all.stream()
                .filter(s -> s.getReportId() == reportId)
                .collect(Collectors.toList());
    }
}
