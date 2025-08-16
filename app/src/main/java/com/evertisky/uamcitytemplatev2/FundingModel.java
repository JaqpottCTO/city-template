package com.evertisky.uamcitytemplatev2;

import android.os.Parcel;
import android.os.Parcelable;

public class FundingModel implements Parcelable {
    private final String title;
    private final String briefDescription;
    private final String fullDescription;

    public FundingModel(String title, String briefDescription, String fullDescription) {
        this.title = title;
        this.briefDescription = briefDescription;
        this.fullDescription = fullDescription;
    }

    public String getTitle() {
        return title;
    }

    public String getBriefDescription() {
        return briefDescription;
    }

    public String getFullDescription() {
        return fullDescription;
    }

    protected FundingModel(Parcel in) {
        title = in.readString();
        briefDescription = in.readString();
        fullDescription = in.readString();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(title);
        dest.writeString(briefDescription);
        dest.writeString(fullDescription);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<FundingModel> CREATOR = new Creator<FundingModel>() {
        @Override
        public FundingModel createFromParcel(Parcel in) {
            return new FundingModel(in);
        }

        @Override
        public FundingModel[] newArray(int size) {
            return new FundingModel[size];
        }
    };

    @Override
    public String toString() {
        return title + ": " + briefDescription;
    }
}
