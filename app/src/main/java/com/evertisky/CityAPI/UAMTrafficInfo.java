package com.evertisky.CityAPI;

public class UAMTrafficInfo {
    private String voxelID;
    private int droneCongestionLevel;
    private int evtolCongestionLevel;
    private String description;
    // Define VehicleType as an enum within UAMTrafficInfo
    public enum VehicleType {
        DRONE, EVTOL
    }
    // Constructor
    public UAMTrafficInfo(String voxelID, int droneCongestionLevel, int evtolCongestionLevel, String description) {
        this.voxelID = voxelID;
        this.droneCongestionLevel = droneCongestionLevel;
        this.evtolCongestionLevel = evtolCongestionLevel;
        this.description = description;
    }

    // Getters and Setters
    public String getVoxelID() {
        return voxelID;
    }

    public void setVoxelID(String voxelID) {
        this.voxelID = voxelID;
    }

    public int getDroneCongestionLevel() {
        return droneCongestionLevel;
    }

    public void setDroneCongestionLevel(int droneCongestionLevel) {
        if(droneCongestionLevel < 0) {
            throw new IllegalArgumentException("Drone congestion level cannot be negative.");
        }
        this.droneCongestionLevel = droneCongestionLevel;
    }

    public int getEvtolCongestionLevel() {
        return evtolCongestionLevel;
    }

    public void setEvtolCongestionLevel(int evtolCongestionLevel) {
        if(evtolCongestionLevel < 0) {
            throw new IllegalArgumentException("eVTOL congestion level cannot be negative.");
        }
        this.evtolCongestionLevel = evtolCongestionLevel;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getCombinedCongestionLevel() {
        return (droneCongestionLevel + evtolCongestionLevel) / 2;
    }

}
