package com.evertisky.CityAPI;

public class CityAPIAreaDetail {

    private String id;
    private String title;
    private String description;

    public CityAPIAreaDetail(String id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
    }

    // Getters
    public String getId() {
        return id;  // Fixed: Should return the id field
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getFormattedDetails() {
        return "ID: " + id + ", Title: " + title + ", Description: " + description;
    }

    // Setters if needed
    public void setId(String id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
