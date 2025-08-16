package com.evertisky.livinglabsv1;

public class SelectionItem {
    private final String title;
    private final String description;

    public SelectionItem(String title, String description) {
        this.title = title;
        this.description = description;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }
}

