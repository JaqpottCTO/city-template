// OwnershipModel.java
package com.evertisky.uamcitytemplatev2;

import android.os.Parcel;
import android.os.Parcelable;

public class OwnershipModel implements Parcelable {
    private final String title;
    private final String description;
    private final String detailDescription;

    public OwnershipModel(String title, String description, String detailDescription) {
        this.title = title;
        this.description = description;
        this.detailDescription = detailDescription;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }
    public String getDetailDescription() {
        return detailDescription;
    }
    protected OwnershipModel(Parcel in) {
        title = in.readString();
        description = in.readString();
        detailDescription = in.readString();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(title);
        dest.writeString(description);
        dest.writeString(detailDescription);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<OwnershipModel> CREATOR = new Creator<OwnershipModel>() {
        @Override
        public OwnershipModel createFromParcel(Parcel in) {
            return new OwnershipModel(in);
        }

        @Override
        public OwnershipModel[] newArray(int size) {
            return new OwnershipModel[size];
        }
    };

    @Override
    public String toString() {
        return title + ": " + description + " + detailDescription "; // Adjust this according to how you want the data to be displayed
    }
}
