package com.evertisky.CityAPI;

import java.util.Objects;

public class CityAPITrafficSummary {
    private final String id; // New field if you decide to add an ID
    private String type;
    private int groundTraffic;
    private int airTraffic;
    private int totalTraffic;

    public CityAPITrafficSummary(String id, String type, int groundTraffic, int airTraffic, int totalTraffic) {
        this.id = id; // Set the id in the constructor
        this.type = type;
        this.groundTraffic = groundTraffic;
        this.airTraffic = airTraffic;
        this.totalTraffic = totalTraffic;
    }

    public String getId() {
        return id;
    }

    // Method to get a formatted message summarizing the traffic data
    public String getMessage() {
        return String.format("%s Traffic - Ground: %d, Air: %d, Total: %d", type, groundTraffic, airTraffic, totalTraffic);
    }

    // Getters for individual fields
    public String getType() {
        return type;
    }

    public int getGroundTraffic() {
        return groundTraffic;
    }

    public int getAirTraffic() {
        return airTraffic;
    }

    public int getTotalTraffic() {
        return totalTraffic;
    }

    // Optional: setters if you need to modify fields after creation
    public void setType(String type) {
        this.type = type;
    }

    public void setGroundTraffic(int groundTraffic) {
        this.groundTraffic = groundTraffic;
    }

    public void setAirTraffic(int airTraffic) {
        this.airTraffic = airTraffic;
    }

    public void setTotalTraffic(int totalTraffic) {
        this.totalTraffic = totalTraffic;
    }

    // This method provides detailed traffic information
    public String getTrafficDetails() {
        return String.format("%s Traffic - Ground: %d, Air: %d, Total: %d", type, groundTraffic, airTraffic, totalTraffic);
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CityAPITrafficSummary that = (CityAPITrafficSummary) o;
        return groundTraffic == that.groundTraffic &&
                airTraffic == that.airTraffic &&
                totalTraffic == that.totalTraffic &&
                Objects.equals(id, that.id) &&
                Objects.equals(type, that.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, type, groundTraffic, airTraffic, totalTraffic);
    }
}



