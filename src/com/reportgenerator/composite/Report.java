package com.reportgenerator.composite;

import java.util.ArrayList;
import java.util.List;

public class Report implements ReportComponent {

    private final String name;
    private final List<ReportComponent> sections;

    public Report(String name) {
        this.name = name;
        this.sections = new ArrayList<>();
    }

    public void add(ReportComponent component) {
        sections.add(component);
    }

    public void remove(ReportComponent component) {
        sections.remove(component);
    }

    public List<ReportComponent> getSections() {
        return new ArrayList<>(sections);
    }

    @Override
    public String render() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== REPORT: ").append(name).append(" ===\n");
        for (ReportComponent section : sections) {
            sb.append(section.render()).append("\n");
        }
        return sb.toString();
    }

    @Override
    public String getName() {
        return name;
    }
}
