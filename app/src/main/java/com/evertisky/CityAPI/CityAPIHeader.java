package com.evertisky.CityAPI;

import android.os.Parcel;
import android.os.Parcelable;

public class CityAPIHeader implements Parcelable {
    private String cityName;
    private String sectorName;
    private String vertiportName;

    // Constructor
    public CityAPIHeader(String cityName, String sectorName, String vertiportName) {
        this.cityName = cityName;
        this.sectorName = sectorName;
        this.vertiportName = vertiportName;
    }

    protected CityAPIHeader(Parcel in) {
        cityName = in.readString();
        sectorName = in.readString();
        vertiportName = in.readString();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(cityName);
        dest.writeString(sectorName);
        dest.writeString(vertiportName);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<CityAPIHeader> CREATOR = new Creator<CityAPIHeader>() {
        @Override
        public CityAPIHeader createFromParcel(Parcel in) {
            return new CityAPIHeader(in);
        }

        @Override
        public CityAPIHeader[] newArray(int size) {
            return new CityAPIHeader[size];
        }
    };

    // Getters
    public String getCityName() {
        return cityName;
    }
}
