package com.evertisky.CityAPI;

import android.widget.TextView;

public class APIOperationalData {
    private int trafficVolume;
    private int trafficCapacity;
    private String safetyRating; // Example of how you might store a safety rating

    public APIOperationalData(int trafficVolume, int trafficCapacity, String safetyRating) {
        this.trafficVolume = trafficVolume;
        this.trafficCapacity = trafficCapacity;
        this.safetyRating = safetyRating;
    }

    // Method to update the UI with operational data
    public void updateUseCaseView(TextView trafficVolumeTextView) {
        // Update traffic volume text view
        trafficVolumeTextView.setText(String.valueOf(trafficVolume));
    }

    // Getter for trafficVolume
    public int getTrafficVolume() {
        return trafficVolume;
    }

    // Setter for trafficVolume
    public void setTrafficVolume(int trafficVolume) {
        this.trafficVolume = trafficVolume;
    }

    // Getter for trafficCapacity
    public int getTrafficCapacity() {
        return trafficCapacity;
    }

    // Setter for trafficCapacity
    public void setTrafficCapacity(int trafficCapacity) {
        this.trafficCapacity = trafficCapacity;
    }

    // Getter for safetyRating
    public String getSafetyRating() {
        return safetyRating;
    }

    // Setter for safetyRating
    public void setSafetyRating(String safetyRating) {
        this.safetyRating = safetyRating;
    }

    // Add more fields and methods as needed...
}
