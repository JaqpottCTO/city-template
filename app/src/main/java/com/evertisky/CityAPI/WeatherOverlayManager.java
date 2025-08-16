package com.evertisky.CityAPI;

import java.util.HashMap;
import java.util.Map;

public class WeatherOverlayManager implements IVoxelOverlay {
    private final Map<String, Boolean> overlayVisibilityMap = new HashMap<>();

    @Override
    public void displayOverlay(String voxelID) {
        // Implementation to overlay weather data on the specified voxel
        overlayVisibilityMap.put(voxelID, true);
        System.out.println("Displaying weather overlay for voxel: " + voxelID);
    }

    @Override
    public void hideOverlay(String voxelID) {
        // Implementation to hide weather overlay for the specified voxel
        overlayVisibilityMap.put(voxelID, false);
        System.out.println("Hiding weather overlay for voxel: " + voxelID);
    }

    @Override
    public boolean isOverlayVisible(String voxelID) {
        // Return visibility status of the weather overlay for the specified voxel
        return overlayVisibilityMap.getOrDefault(voxelID, false);
    }
}
