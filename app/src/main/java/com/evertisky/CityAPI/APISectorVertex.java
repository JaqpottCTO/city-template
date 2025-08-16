package com.evertisky.CityAPI;

public class APISectorVertex {
    private double latitude;
    private double longitude;

    // Default constructor for Firebase deserialization
    public APISectorVertex() {}

    public APISectorVertex(double latitude, double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // Getter methods
    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }
}
