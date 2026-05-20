package com.reportgenerator.template;

import com.reportgenerator.cache.ReportCache;
import com.reportgenerator.composite.ReportComponent;
import com.reportgenerator.exception.ExportException;
import com.reportgenerator.strategy.ExportStrategy;

public abstract class ReportGenerator {

    private ExportStrategy exportStrategy;
    private final ReportCache cache;
    public ReportComponent builtReport;

    protected ReportGenerator(ExportStrategy exportStrategy, ReportCache cache) {
        this.exportStrategy = exportStrategy;
        this.cache = cache;
    }

    public final String generate(int reportId) throws ExportException {
        String cacheKey = reportId + "_" + exportStrategy.getFormatName();
        if (cache.contains(cacheKey)) {
            System.out.println("[CACHE HIT] " + cacheKey);
            return cache.get(cacheKey).get();
        }

        prepareData(reportId);
        format();
        String result = export();
        notify(reportId, exportStrategy.getFormatName());

        cache.put(cacheKey, result);
        return result;
    }

    protected abstract void prepareData(int reportId) throws ExportException;

    protected abstract void format();

    protected String export() throws ExportException {
        return exportStrategy.export(builtReport);
    }

    protected void notify(int reportId, String format) {
        System.out.println("[NOTIFY] Report #" + reportId + " exported as " + format);
    }

    public void setExportStrategy(ExportStrategy strategy) {
        this.exportStrategy = strategy;
    }
}
