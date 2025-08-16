package com.evertisky.CityAPI;

public class CityAPIUpdate {
    private String id;
    private String message;

    public CityAPIUpdate(String id, String message) {
        this.id = id;
        this.message = message;
    }

    public String getId() {
        return id;
    }

    public String getMessage() {
        return message;
    }
}
