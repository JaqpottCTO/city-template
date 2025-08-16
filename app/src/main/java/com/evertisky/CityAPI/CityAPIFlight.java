package com.evertisky.CityAPI;

public class CityAPIFlight {
    private String id;
    private String startLocation;
    private String endLocation;
    private String status;

    public CityAPIFlight(String id, String startLocation, String endLocation, String status) {
        this.id = id;
        this.startLocation = startLocation;
        this.endLocation = endLocation;
        this.status = status;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public String getStartLocation() {
        return startLocation;
    }

    public String getEndLocation() {
        return endLocation;
    }

    public String getStatus() {
        return status;
    }
}
