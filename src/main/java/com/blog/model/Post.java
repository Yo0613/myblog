package com.blog.model;

import java.time.LocalDate;

public class Post {
    private int id;
    private String title;
    private LocalDate date;
    private String summary;
    private String body;

    public Post() {}

    public Post(int id, String title, LocalDate date, String summary, String body) {
        this.id = id;
        this.title = title;
        this.date = date;
        this.summary = summary;
        this.body = body;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }
}