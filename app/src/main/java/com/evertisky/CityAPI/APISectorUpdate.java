package com.evertisky.CityAPI;

public class APISectorUpdate {
    private final String sectorId;
    private final String newActivityLevel;

    public APISectorUpdate(String sectorId, String newActivityLevel) {
        this.sectorId = sectorId;
        this.newActivityLevel = newActivityLevel;
    }

    public String getSectorId() {
        return sectorId;
    }

    public String getNewActivityLevel() {
        return newActivityLevel;
    }
}
