package com.evertisky.CityAPI;

import android.os.Parcel;
import android.os.Parcelable;

public class CityAPIMapConfig implements Parcelable {
    private double latitude;
    private double longitude;
    private float zoomLevel;

    public CityAPIMapConfig(double latitude, double longitude, float zoomLevel) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.zoomLevel = zoomLevel;
    }

    protected CityAPIMapConfig(Parcel in) {
        latitude = in.readDouble();
        longitude = in.readDouble();
        zoomLevel = in.readFloat();
    }

    public static final Creator<CityAPIMapConfig> CREATOR = new Creator<CityAPIMapConfig>() {
        @Override
        public CityAPIMapConfig createFromParcel(Parcel in) {
            return new CityAPIMapConfig(in);
        }

        @Override
        public CityAPIMapConfig[] newArray(int size) {
            return new CityAPIMapConfig[size];
        }
    };

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public float getZoomLevel() {
        return zoomLevel;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeDouble(latitude);
        parcel.writeDouble(longitude);
        parcel.writeFloat(zoomLevel);
    }
}
