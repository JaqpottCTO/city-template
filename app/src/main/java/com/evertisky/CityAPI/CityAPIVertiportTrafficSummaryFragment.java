package com.evertisky.CityAPI;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.evertisky.uamcitytemplatev2.R;

public class CityAPIVertiportTrafficSummaryFragment extends Fragment {

    private TextView groundTrafficView;
    private TextView airborneTrafficView;
    private TextView totalTrafficView;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cityapi_vertiport_traffic_summary, container, false);

        groundTrafficView = view.findViewById(R.id.vertiportGroundTraffic);
        airborneTrafficView = view.findViewById(R.id.vertiportAirborneTraffic);
        totalTrafficView = view.findViewById(R.id.vertiportTotalTraffic);

        // TODO: Fetch and display the traffic data for the vertiport here

        return view;
    }

    // TODO: Implement data fetching and view updating logic
}
