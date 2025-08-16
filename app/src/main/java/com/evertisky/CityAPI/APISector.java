package com.evertisky.CityAPI;

import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.LatLng;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class APISector implements Serializable {

    private String id;
    private String name;
    private String activityLevel;
    private List<LatLng> vertices = new ArrayList<>();
    private int trafficVolume; // Traffic volume for the sector.

    // Default constructor
    public APISector() {
    }

    // Constructor with parameters
    public APISector(String id, String name, String activityLevel) {
        this.id = id;
        this.name = name;
        this.activityLevel = activityLevel;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getActivityLevel() {
        return activityLevel;
    }

    public void setActivityLevel(String activityLevel) {
        this.activityLevel = activityLevel;
    }

    public List<LatLng> getVertices() {
        return vertices;
    }

    public void setVertices(List<LatLng> vertices) {
        this.vertices = vertices; // Directly use LatLng list
    }

    public int getTrafficVolume() {
        return trafficVolume;
    }

    public void setTrafficVolume(int trafficVolume) {
        this.trafficVolume = trafficVolume;
    }

    // Helper methods to work with vertices
    public double getPrimaryVertexLatitude() {
        return !vertices.isEmpty() ? vertices.get(0).latitude : 0;
    }

    public double getPrimaryVertexLongitude() {
        return !vertices.isEmpty() ? vertices.get(0).longitude : 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof APISector)) return false;
        APISector sector = (APISector) o;
        return Objects.equals(id, sector.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @NonNull
    @Override
    public String toString() {
        return "APISector{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", activityLevel='" + activityLevel + '\'' +
                ", vertices=" + vertices +
                ", trafficVolume=" + trafficVolume +
                '}';
    }
}
