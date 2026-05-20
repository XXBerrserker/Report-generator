package com.reportgenerator.composite;

public class Text implements ReportComponent {

    private final String name;
    private final String content;

    public Text(String name, String content) {
        this.name = name;
        this.content = content;
    }

    @Override
    public String render() {
        return "  [TEXT: " + name + "] " + content;
    }

    @Override
    public String getName() {
        return name;
    }
}
