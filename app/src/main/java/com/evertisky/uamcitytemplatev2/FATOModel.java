package com.evertisky.uamcitytemplatev2;

import android.os.Parcel;
import android.os.Parcelable;

public class FATOModel implements Parcelable {
    private final String title;
    private final String description;
    private boolean isSelected;  // New field to keep track of selection status

    // Constructor
    public FATOModel(String title, String description) {
        this.title = title;
        this.description = description;
        this.isSelected = false;  // Initialize to false
    }

    // Getter methods
    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public boolean isSelected() {  // New getter for isSelected
        return isSelected;
    }

    // Setter for isSelected
    public void setSelected(boolean selected) {
        isSelected = selected;
    }

    @Override
    public String toString() {
        return title + ": " + description;
    }

    // Parcelable implementation
    protected FATOModel(Parcel in) {
        title = in.readString();
        description = in.readString();
        isSelected = in.readByte() != 0;  // Add this line
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(title);
        dest.writeString(description);
        dest.writeByte((byte) (isSelected ? 1 : 0));  // Add this line
    }

    public static final Creator<FATOModel> CREATOR = new Creator<FATOModel>() {
        @Override
        public FATOModel createFromParcel(Parcel in) {
            return new FATOModel(in);
        }

        @Override
        public FATOModel[] newArray(int size) {
            return new FATOModel[size];
        }
    };
}
