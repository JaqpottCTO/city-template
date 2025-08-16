package com.evertisky.CityAPI;

public class UseCase {
    private String title;
    private String description;
    // Add other fields relevant to your use case
    private final String id;

    public UseCase(String title, String description, String id) {
        this.title = title;
        this.description = description;
        this.id = id;
    }

    // Getter methods
    public String getTitle() {
        return title;
    }
    public String getDescription() {
        return description;
    }
    public String getId() { return id; }
    // Setter methods, if needed
    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }



    // Add other getter and setter methods as necessary
}

