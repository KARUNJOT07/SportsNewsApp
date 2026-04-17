package com.example.sportsnewsapp; // <-- use YOUR package name

public class NewsItem {
    private int id;
    private String title;
    private String description;
    private int imageResId;
    private String category;
    private boolean isFeatured;

    public NewsItem(int id, String title, String description, int imageResId, String category, boolean isFeatured) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.imageResId = imageResId;
        this.category = category;
        this.isFeatured = isFeatured;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public int getImageResId() { return imageResId; }
    public String getCategory() { return category; }
    public boolean isFeatured() { return isFeatured; }
}