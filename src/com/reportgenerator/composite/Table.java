package com.reportgenerator.composite;

public class Table implements ReportComponent {

    private final String name;
    private final String content;

    public Table(String name, String content) {
        this.name = name;
        this.content = content;
    }

    @Override
    public String render() {
        return "  [TABLE: " + name + "] | " + content + " |";
    }

    @Override
    public String getName() {
        return name;
    }
}
