package com.evertisky.CityAPI;

import java.util.Random;

public class UAMTrafficDataService {
    private Random random = new Random();

    // Simulates fetching UAM traffic data for a specific sector
    public UAMTrafficInfo fetchTrafficInfoForSector(String voxelID) {
        // Randomly generate separate traffic data for drones and eVTOLs for demonstration purposes
        int droneCongestionLevel = 1 + random.nextInt(100); // Random congestion level for drones between 1 and 100
        int evtolCongestionLevel = 1 + random.nextInt(100); // Random congestion level for eVTOLs between 1 and 100
        String description = String.format("Drone congestion: %d, eVTOL congestion: %d", droneCongestionLevel, evtolCongestionLevel);

        // Instantiate UAMTrafficInfo with the provided data
        return new UAMTrafficInfo(voxelID, droneCongestionLevel, evtolCongestionLevel, description);
    }
}
