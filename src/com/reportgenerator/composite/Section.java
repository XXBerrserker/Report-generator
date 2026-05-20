package com.reportgenerator.composite;

import java.util.ArrayList;
import java.util.List;

public class Section implements ReportComponent {

    private final String name;
    private final List<ReportComponent> elements;

    public Section(String name) {
        this.name = name;
        this.elements = new ArrayList<>();
    }

    public void add(ReportComponent component) {
        elements.add(component);
    }

    public void remove(ReportComponent component) {
        elements.remove(component);
    }

    @Override
    public String render() {
        StringBuilder sb = new StringBuilder();
        sb.append("  [SECTION: ").append(name).append("]\n");
        for (ReportComponent element : elements) {
            sb.append("  ").append(element.render()).append("\n");
        }
        return sb.toString();
    }

    @Override
    public String getName() {
        return name;
    }
}
