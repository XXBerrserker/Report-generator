package com.reportgenerator.decorator;

import com.reportgenerator.composite.ReportComponent;

public class PaginationDecorator extends ReportDecorator {

    private static final int LINES_PER_PAGE = 10;

    public PaginationDecorator(ReportComponent wrapped) {
        super(wrapped);
    }

    @Override
    public String render() {
        String[] lines = wrapped.render().split("\n");
        StringBuilder sb = new StringBuilder();
        int page = 1;
        for (int i = 0; i < lines.length; i++) {
            if (i > 0 && i % LINES_PER_PAGE == 0) {
                sb.append("--- Page ").append(page).append(" ---\n");
                page++;
            }
            sb.append(lines[i]).append("\n");
        }
        sb.append("--- Page ").append(page).append(" ---\n");
        return sb.toString();
    }
}
