package com.evertisky.CityAPI;

import android.os.Parcel;
import android.os.Parcelable;

public class CityAPIHeaderConfig implements Parcelable {
    private String cityName;
    private String sectorName;
    private String vertiportName;

    public CityAPIHeaderConfig(String cityName, String sectorName, String vertiportName) {
        this.cityName = cityName;
        this.sectorName = sectorName;
        this.vertiportName = vertiportName;
    }

    protected CityAPIHeaderConfig(Parcel in) {
        cityName = in.readString();
        sectorName = in.readString();
        vertiportName = in.readString();
    }

    public static final Creator<CityAPIHeaderConfig> CREATOR = new Creator<CityAPIHeaderConfig>() {
        @Override
        public CityAPIHeaderConfig createFromParcel(Parcel in) {
            return new CityAPIHeaderConfig(in);
        }

        @Override
        public CityAPIHeaderConfig[] newArray(int size) {
            return new CityAPIHeaderConfig[size];
        }
    };

    public String getCityName() {
        return cityName;
    }

    public String getSectorName() {
        return sectorName;
    }

    public String getVertiportName() {
        return vertiportName;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(cityName);
        parcel.writeString(sectorName);
        parcel.writeString(vertiportName);
    }
}

