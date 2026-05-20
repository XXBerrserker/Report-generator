package com.reportgenerator.entity;

import java.time.LocalDate;

public class ReportData {

    private final int id;
    private final String title;
    private final String author;
    private final LocalDate creationDate;

    public ReportData(int id, String title, String author, LocalDate creationDate) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.creationDate = creationDate;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    @Override
    public String toString() {
        return "ReportData{"
                + "id=" + id
                + ", title='" + title + '\''
                + ", author='" + author + '\''
                + ", creationDate=" + creationDate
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
        ReportData other = (ReportData) obj;
        return id == other.id
                && title.equals(other.title)
                && author.equals(other.author)
                && creationDate.equals(other.creationDate);
    }

    @Override
    public int hashCode() {
        int result = id;
        result = 31 * result + title.hashCode();
        result = 31 * result + author.hashCode();
        result = 31 * result + creationDate.hashCode();
        return result;
    }
}
