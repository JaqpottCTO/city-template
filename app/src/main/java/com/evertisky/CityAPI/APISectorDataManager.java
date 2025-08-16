package com.evertisky.CityAPI;

import android.util.Log;

import androidx.annotation.NonNull;

import com.firebase.geofire.GeoFire;
import com.firebase.geofire.GeoLocation;
import com.google.android.gms.maps.model.LatLng;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class APISectorDataManager {
    private final DatabaseReference mDatabaseReference;
    private DatabaseReference sectorsRef;

    private final GeoFire mGeoFire;
    private List<APISector> sectors;
    private Random random = new Random();
    public interface DataListener {
        void onDataFetched(List<APISector> sectors);
    }
    public APISectorDataManager(DatabaseReference databaseReference) {
        this.mDatabaseReference = FirebaseDatabase.getInstance().getReference();
        this.sectorsRef = mDatabaseReference.child("sectors");
        this.sectors = new ArrayList<>();
        this.mGeoFire = new GeoFire(databaseReference.child("vertiports"));
    }
    public void setupInitialSectorIfNeeded() {
        // Initial sector setup logic, including checking and populating initial data
        checkAndPopulateInitialSectors(() -> {
            Log.d("APISectorDataManager", "Initial sectors setup completed.");
        });
    }
    private void checkAndPopulateInitialSectors(Runnable completionCallback) {
        sectorsRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                if (!dataSnapshot.exists()) {
                    populateInitialData();
                }
                if (completionCallback != null) completionCallback.run();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                Log.e("APISectorDataManager", "Failed to check initial sectors", databaseError.toException());
            }
        });
    }
    private void populateInitialData() {
        // Populating initial sector data and setting location in GeoFire
        APISector sector1 = new APISector("sector1", "Chicago Vertiport 1", "Low");
        List<LatLng> sectorVertices = new ArrayList<>();
        sectorVertices.add(new LatLng(41.78132590445748, -87.62418657275805));
        sectorVertices.add(new LatLng(41.77264570276905, -87.62367856100545));
        sectorVertices.add(new LatLng(41.772005579349035, -87.64479290992163));
        sectorVertices.add(new LatLng(41.78135074706514, -87.64530789404155));
        sector1.setVertices(sectorVertices);

        sectorsRef.child(sector1.getId()).setValue(sector1);
        mGeoFire.setLocation("vertiport1", new GeoLocation(41.78132590445748, -87.62418657275805));
    }

    public void ensureInitialSectors(Runnable onCompletion) {
        sectorsRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                if (!dataSnapshot.exists()) {
                    // Assuming you have a method to populate initial sectors
                    populateInitialData();
                }
                // Call the onCompletion runnable to proceed with the app's flow
                if (onCompletion != null) {
                    onCompletion.run();
                }
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                Log.e("APISectorDataManager", "Failed to check initial sectors", databaseError.toException());
                // Handle the error or retry as needed
                if (onCompletion != null) {
                    onCompletion.run();
                }
            }
        });
    }
                public void fetchSectors(final DataListener listener) {
                mDatabaseReference.child("sectors").addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                        sectors.clear();
                        for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                            APISector sector = snapshot.getValue(APISector.class);
                            if (sector != null) { // Make sure to check for null to avoid adding null sectors
                                sectors.add(sector);
                            }
                        }
                        listener.onDataFetched(sectors);
                    }

                    public void updateSectorActivityLevel(String sectorId, String newActivityLevel) {
                        for (APISector sector : sectors) { // Assuming 'sectors' is a list of Sector objects
                            if (sector.getId().equals(sectorId)) {
                                sector.setActivityLevel(newActivityLevel);
                                // Assuming there's logic to update this change back to Firebase
                                mDatabaseReference.child("sectors").child(sectorId).child("activityLevel").setValue(newActivityLevel)
                                        .addOnSuccessListener(aVoid -> Log.d("DataManager", "Activity level updated successfully"))
                                        .addOnFailureListener(e -> Log.e("DataManager", "Failed to update activity level", e));
                                break; // Exit loop once the matching sector is found and updated
                            }
                        }
                        // Notify any observers of the data change, e.g., update UI
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError databaseError) {
                        Log.e("SectorDataManager", "Data fetch cancelled or failed", databaseError.toException());
                    }
                });
            }

            public void generateMockTrafficData(Map<String, UAMTrafficInfo> trafficInfoMap) {
                for (String voxelID : trafficInfoMap.keySet()) {
                    int droneCongestion = random.nextInt(UAMTrafficConfig.MEDIUM_MAX + 10);
                    int evtolCongestion = random.nextInt(UAMTrafficConfig.MEDIUM_MAX + 10);

                    String description = String.format("eVTOLs: %d, Drones: %d", evtolCongestion, droneCongestion);
                    UAMTrafficInfo trafficInfo = new UAMTrafficInfo(
                            voxelID, droneCongestion, evtolCongestion, description);

                    trafficInfoMap.put(voxelID, trafficInfo);
                }
            }

            private int generateTrafficVolume() {
                return 1 + random.nextInt(UAMTrafficConfig.MEDIUM_MAX + 10); // Adjust based on your definition of high traffic
            }

            private int determineCongestionLevel(int totalVehicles) {
                if (totalVehicles <= UAMTrafficConfig.LOW_MAX) return 0; // Low
                else if (totalVehicles <= UAMTrafficConfig.MEDIUM_MAX) return 50; // Medium
                else return 100; // High
            }

            private UAMTrafficInfo.VehicleType determineDominantVehicleType(int evtols, int drones) {
                return evtols > drones ? UAMTrafficInfo.VehicleType.EVTOL : UAMTrafficInfo.VehicleType.DRONE;
            }

            public void updateSectorTrafficInfo(String voxelID) {
                // Simulated congestion levels for drones and eVTOLs, for example purposes
                int droneCongestion = simulateCongestionLevel();
                int evtolCongestion = simulateCongestionLevel();

                // Description based on congestion levels - this is simplified for illustration
                String description = "Traffic update: Drones=" + droneCongestion + ", eVTOLs=" + evtolCongestion;

                // Create a new UAMTrafficInfo instance with the updated data
                UAMTrafficInfo updatedTrafficInfo = new UAMTrafficInfo(
                        voxelID,
                        droneCongestion,
                        evtolCongestion,
                        description);

                // Assuming a method to apply this updated information to a data structure or system
                applyTrafficInfoUpdate(voxelID, updatedTrafficInfo);
            }

            /**
             * Simulates congestion level generation for demonstration purposes.
             *
             * @return A randomly generated congestion level.
             */
            private int simulateCongestionLevel() {
                return new java.util.Random().nextInt(100); // Random level between 0 (no congestion) and 100 (max congestion)
            }

            /**
             * Applies the updated traffic information to the relevant system or structure.
             * This could involve updating a map overlay, storing info in a database, etc.
             *
             * @param voxelID     The sector identifier for which traffic info is updated.
             * @param trafficInfo The updated traffic information.
             */
            private void applyTrafficInfoUpdate(String voxelID, UAMTrafficInfo trafficInfo) {
                // Example implementation: Update traffic info in Firebase
                mDatabaseReference.child("trafficInfo").child(voxelID).setValue(trafficInfo)
                        .addOnSuccessListener(aVoid -> Log.d("APISectorDataManager", "Traffic info updated successfully for " + voxelID))
                        .addOnFailureListener(e -> Log.e("APISectorDataManager", "Failed to update traffic info for " + voxelID, e));
            }
        }

