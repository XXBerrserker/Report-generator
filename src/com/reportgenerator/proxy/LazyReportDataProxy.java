package com.reportgenerator.proxy;

import com.reportgenerator.entity.SectionData;
import com.reportgenerator.exception.DataLoadException;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LazyReportDataProxy implements ReportDataLoader {

    private final Path sectionsPath;
    private RealReportDataLoader realLoader;
    private final Map<Integer, List<SectionData>> cache = new HashMap<>();

    public LazyReportDataProxy(Path sectionsPath) {
        this.sectionsPath = sectionsPath;
    }

    @Override
    public List<SectionData> loadSections(int reportId) throws DataLoadException {
        if (cache.containsKey(reportId)) {
            return cache.get(reportId);
        }
        if (realLoader == null) {
            realLoader = new RealReportDataLoader(sectionsPath);
        }
        List<SectionData> sections = realLoader.loadSections(reportId);
        cache.put(reportId, sections);
        return sections;
    }

    public boolean isLoaderInitialized() {
        return realLoader != null;
    }
}
