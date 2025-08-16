package com.evertisky.CityAPI;

public class CityAPICommercialActivity {
    private String id;
    private String description;

    public CityAPICommercialActivity(String id, String description) {
        this.id = id;
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        CityAPICommercialActivity that = (CityAPICommercialActivity) obj;
        return id.equals(that.id) && description.equals(that.description);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id, description);
    }
}
