package com.reportgenerator.template;

import com.reportgenerator.cache.ReportCache;
import com.reportgenerator.composite.Chart;
import com.reportgenerator.composite.Report;
import com.reportgenerator.composite.Section;
import com.reportgenerator.composite.Table;
import com.reportgenerator.composite.Text;
import com.reportgenerator.entity.ReportData;
import com.reportgenerator.entity.SectionData;
import com.reportgenerator.exception.DataLoadException;
import com.reportgenerator.exception.ExportException;
import com.reportgenerator.proxy.ReportDataLoader;
import com.reportgenerator.strategy.ExportStrategy;

import java.util.List;
import java.util.Map;

public class StandardReportGenerator extends ReportGenerator {

    private final Map<Integer, ReportData> reportDataMap;
    private final ReportDataLoader dataLoader;
    private List<SectionData> loadedSections;
    private ReportData currentReportData;

    public StandardReportGenerator(ExportStrategy strategy,
                                   ReportCache cache,
                                   Map<Integer, ReportData> reportDataMap,
                                   ReportDataLoader dataLoader) {
        super(strategy, cache);
        this.reportDataMap = reportDataMap;
        this.dataLoader = dataLoader;
    }

    @Override
    protected void prepareData(int reportId) throws ExportException {
        currentReportData = reportDataMap.get(reportId);
        if (currentReportData == null) {
            throw new ExportException("No ReportData found for id=" + reportId);
        }
        try {
            loadedSections = dataLoader.loadSections(reportId);
        } catch (DataLoadException e) {
            throw new ExportException("Failed to load sections for report " + reportId, e);
        }
    }

    @Override
    protected void format() {
        Report report = new Report(currentReportData.getTitle());
        for (SectionData sectionData : loadedSections) {
            Section section = new Section(sectionData.getTitle());
            switch (sectionData.getType()) {
                case TABLE:
                    section.add(new Table(sectionData.getTitle(), sectionData.getContent()));
                    break;
                case CHART:
                    section.add(new Chart(sectionData.getTitle(), sectionData.getContent()));
                    break;
                case TEXT:
                    section.add(new Text(sectionData.getTitle(), sectionData.getContent()));
                    break;
                default:
                    break;
            }
            report.add(section);
        }
        builtReport = report;
    }
}
