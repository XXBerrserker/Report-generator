package com.reportgenerator.composite;

public class Chart implements ReportComponent {

    private final String name;
    private final String content;

    public Chart(String name, String content) {
        this.name = name;
        this.content = content;
    }

    @Override
    public String render() {
        return "  [CHART: " + name + "] (" + content + ")";
    }

    @Override
    public String getName() {
        return name;
    }
}
