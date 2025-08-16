package com.evertisky.uamcitytemplatev2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public class CommercializationOption extends ArrayList<CommercializationOption> implements Parcelable {
    private final String name;
    private final String description;
    private final String priceRange;

    public CommercializationOption(String name, String description, String priceRange) {
        this.name = name;
        this.description = description;
        this.priceRange = priceRange;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getPriceRange() {
        return priceRange;
    }

    // Implement Parcelable methods
    protected CommercializationOption(Parcel in) {
        name = in.readString();
        description = in.readString();
        priceRange = in.readString();
    }

    public static final Creator<CommercializationOption> CREATOR = new Creator<CommercializationOption>() {
        @Override
        public CommercializationOption createFromParcel(Parcel in) {
            return new CommercializationOption(in);
        }

        @Override
        public CommercializationOption[] newArray(int size) {
            return new CommercializationOption[size];
        }
    };

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(name);
        dest.writeString(description);
        dest.writeString(priceRange);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public Object getSelectedVertiport() {
        return null;
    }

    public Object getSelectedFATO() {
        return null;
    }
}
