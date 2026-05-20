package com.reportgenerator.decorator;

import com.reportgenerator.composite.ReportComponent;

public class WatermarkDecorator extends ReportDecorator {

    private final String watermarkText;

    public WatermarkDecorator(ReportComponent wrapped, String watermarkText) {
        super(wrapped);
        this.watermarkText = watermarkText;
    }

    public WatermarkDecorator(ReportComponent wrapped) {
        this(wrapped, "CONFIDENTIAL");
    }

    @Override
    public String render() {
        String stamp = "*** " + watermarkText + " ***";
        return stamp + "\n" + wrapped.render() + stamp + "\n";
    }
}
