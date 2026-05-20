package com.reportgenerator.entity;

public class SectionData {

    private final int id;
    private final int reportId;
    private final String title;
    private final SectionType type;
    private final String content;

    public SectionData(int id, int reportId, String title, SectionType type, String content) {
        this.id = id;
        this.reportId = reportId;
        this.title = title;
        this.type = type;
        this.content = content;
    }

    public int getId() {
        return id;
    }

    public int getReportId() {
        return reportId;
    }

    public String getTitle() {
        return title;
    }

    public SectionType getType() {
        return type;
    }

    public String getContent() {
        return content;
    }

    @Override
    public String toString() {
        return "SectionData{"
                + "id=" + id
                + ", reportId=" + reportId
                + ", title='" + title + '\''
                + ", type=" + type
                + ", content='" + content + '\''
                + '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SectionData other = (SectionData) obj;
        return id == other.id
                && reportId == other.reportId
                && title.equals(other.title)
                && type == other.type
                && content.equals(other.content);
    }

    @Override
    public int hashCode() {
        int result = id;
        result = 31 * result + reportId;
        result = 31 * result + title.hashCode();
        result = 31 * result + type.hashCode();
        result = 31 * result + content.hashCode();
        return result;
    }
}
