package com.evertisky.CityAPI;

import android.os.Parcel;
import android.os.Parcelable;

public class CityAPISegment implements Parcelable {
    private String name;
    private String description;

    // Constructor
    public CityAPISegment(String name, String description) {
        this.name = name;
        this.description = description;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    // Parcelable implementation
    protected CityAPISegment(Parcel in) {
        name = in.readString();
        description = in.readString();
    }

    public static final Creator<CityAPISegment> CREATOR = new Creator<CityAPISegment>() {
        @Override
        public CityAPISegment createFromParcel(Parcel in) {
            return new CityAPISegment(in);
        }

        @Override
        public CityAPISegment[] newArray(int size) {
            return new CityAPISegment[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int flags) {
        parcel.writeString(name);
        parcel.writeString(description);
    }
}
