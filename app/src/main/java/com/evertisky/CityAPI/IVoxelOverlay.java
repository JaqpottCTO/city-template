package com.evertisky.CityAPI;

public interface IVoxelOverlay {
    void displayOverlay(String voxelID);
    void hideOverlay(String voxelID);
    boolean isOverlayVisible(String voxelID);
}
