package com.evertisky.CityAPI;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.evertisky.uamcitytemplatev2.R;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;

public class CityAPIIntimeViewController extends Fragment implements OnMapReadyCallback {
    private RecyclerView updatesRecyclerView;
    private CityAPIUpdateAdapter updatesAdapter;

    private GoogleMap intimeMap; // The map to display flight activities

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cityapi_intime_view, container, false);

        // Initialize the RecyclerView for updates
        updatesRecyclerView = view.findViewById(R.id.updatesRecyclerView);
        updatesRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        updatesAdapter = new CityAPIUpdateAdapter();
        updatesRecyclerView.setAdapter(updatesAdapter);

        // Initialize the map fragment
        SupportMapFragment mapFragment = (SupportMapFragment) getChildFragmentManager().findFragmentById(R.id.intimeMap);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }

        // Load the initial list of updates
        loadUpdates();

        return view;
    }

    // Called when the map is ready to be used
    @Override
    public void onMapReady(GoogleMap googleMap) {
        intimeMap = googleMap;
        // Configure the map for displaying flight activities
        // This may include setting map markers, adjusting the view, etc.
    }

    private void loadUpdates() {
        // Here we would fetch the updates and submit them to the adapter
        updatesAdapter.submitList(CityAPIDummyData.getCityAPIDummyUpdates());
    }

    // Other lifecycle methods for the map
    @Override
    public void onResume() {
        super.onResume();
        // Resume the map view
        // mapView.onResume();
    }

    @Override
    public void onPause() {
        super.onPause();
        // Pause the map view
        // mapView.onPause();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        // Destroy the map view to free up resources
        // mapView.onDestroy();
    }

    // ... additional lifecycle methods as needed
}
