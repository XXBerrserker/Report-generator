package com.reportgenerator.decorator;

import com.reportgenerator.composite.ReportComponent;

import java.time.LocalDate;

public class HeaderDecorator extends ReportDecorator {

    private final String author;
    private final LocalDate date;

    public HeaderDecorator(ReportComponent wrapped, String author, LocalDate date) {
        super(wrapped);
        this.author = author;
        this.date = date;
    }

    @Override
    public String render() {
        String header = "╔══════════════════════════════════════╗\n"
                + "║ Report : " + wrapped.getName() + "\n"
                + "║ Author : " + author + "\n"
                + "║ Date   : " + date + "\n"
                + "╚══════════════════════════════════════╝\n";
        return header + wrapped.render();
    }
}
