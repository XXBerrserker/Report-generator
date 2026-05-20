package com.reportgenerator.decorator;

import com.reportgenerator.composite.ReportComponent;

public abstract class ReportDecorator implements ReportComponent {

    protected final ReportComponent wrapped;

    protected ReportDecorator(ReportComponent wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public String getName() {
        return wrapped.getName();
    }
}
