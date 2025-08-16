package com.evertisky.CityAPI;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

import com.evertisky.uamcitytemplatev2.R;

public class CityAPIOverlayControllerFragment extends Fragment {

    // Parcelable class for future UTM dynamic content
    public static class OverlayConfig implements Parcelable {
        // Fields for the overlay configuration data
        // Example field, adjust according to actual use case
        private String someConfiguration;

        // Constructor
        public OverlayConfig(String someConfiguration) {
            this.someConfiguration = someConfiguration;
        }

        protected OverlayConfig(Parcel in) {
            someConfiguration = in.readString();
        }

        public static final Creator<OverlayConfig> CREATOR = new Creator<OverlayConfig>() {
            @Override
            public OverlayConfig createFromParcel(Parcel in) {
                return new OverlayConfig(in);
            }

            @Override
            public OverlayConfig[] newArray(int size) {
                return new OverlayConfig[size];
            }
        };

        // Getters and setters
        public String getSomeConfiguration() {
            return someConfiguration;
        }

        public void setSomeConfiguration(String someConfiguration) {
            this.someConfiguration = someConfiguration;
        }

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel parcel, int flags) {
            parcel.writeString(someConfiguration);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_cityapi_overlay_controller, container, false);
    }

    // Methods to handle the overlay configuration will go here
    // For example, method to set the overlay configuration in the UI
    public void setOverlayConfig(OverlayConfig config) {
        // Implement logic to update the UI based on the config
        // This is a placeholder method and does not perform any action yet.
    }

    // Additional methods for future dynamic content will go here
}
