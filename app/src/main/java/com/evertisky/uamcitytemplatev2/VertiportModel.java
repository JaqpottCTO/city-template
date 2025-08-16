package com.evertisky.uamcitytemplatev2;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

import androidx.annotation.NonNull;

public class VertiportModel implements Parcelable {
    private final String modelName;
    private final String description;
    private final String shortDescription;
    private final int capacity;
    private final int landingPads;
    private boolean selected;

    // Constructor for creating a VertiportModel instance
    public VertiportModel(String modelName, String description, String shortDescription, int capacity, int landingPads) {
        this.modelName = modelName;
        this.description = description;
        this.shortDescription = shortDescription;
        this.capacity = capacity;
        this.landingPads = landingPads;
    }

       protected VertiportModel(Parcel in) {
        modelName = in.readString();
        description = in.readString();
        shortDescription = in.readString();
        capacity = in.readInt();
        landingPads = in.readInt();
        selected = in.readByte() != 0;
    }

    public static final Creator<VertiportModel> CREATOR = new Creator<VertiportModel>() {
        @Override
        public VertiportModel createFromParcel(Parcel in) {
            return new VertiportModel(in);
        }

        @Override
        public VertiportModel[] newArray(int size) {
            return new VertiportModel[size];
        }
    };

    // Getter methods
    public String getModelName() {
        return modelName;
    }

    public String getDescription() {
        return description;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getLandingPads() {
        return landingPads;
    }

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    // Overriding the toString method for meaningful display
    @Override
    public String toString() {
        return "Vertiport Model Name: " + modelName + "\n" +
                "Description: " + description + "\n" +
                "Short Description: " + shortDescription + "\n" +
                "Capacity: " + capacity + "\n" +
                "Landing Pads: " + landingPads;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(modelName);
        dest.writeString(description);
        dest.writeString(shortDescription);
        dest.writeInt(capacity);
        dest.writeInt(landingPads);
        dest.writeByte((byte) (selected ? 1 : 0));
    }
    public void setSelectedVertiport(boolean selectedVertiport) {
        Log.d("ConfirmationViewModel", "setSelectedVertiport called with: " + selectedVertiport);
        this.selected = selectedVertiport;
    }
}


