package com.evertisky.CityAPI;

import java.util.HashMap;
import java.util.Map;

public class EmergencyOverlayManager implements IVoxelOverlay {
    private final Map<String, Boolean> overlayVisibilityMap = new HashMap<>();

    @Override
    public void displayOverlay(String voxelID) {
        // Display emergency response overlay for the specified voxel
        overlayVisibilityMap.put(voxelID, true);
        System.out.println("Displaying emergency overlay for voxel: " + voxelID);
    }

    @Override
    public void hideOverlay(String voxelID) {
        // Hide emergency response overlay for the specified voxel
        overlayVisibilityMap.put(voxelID, false);
        System.out.println("Hiding emergency overlay for voxel: " + voxelID);
    }

    @Override
    public boolean isOverlayVisible(String voxelID) {
        // Return visibility status of the emergency response overlay for the specified voxel
        return overlayVisibilityMap.getOrDefault(voxelID, false);
    }
}

