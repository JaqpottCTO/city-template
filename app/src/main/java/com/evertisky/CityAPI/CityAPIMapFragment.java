package com.evertisky.CityAPI;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.evertisky.uamcitytemplatev2.R;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class CityAPIMapFragment extends Fragment implements OnMapReadyCallback {

    public static CityAPIMapFragment newInstance(CityAPIMapConfig config) {
        CityAPIMapFragment fragment = new CityAPIMapFragment();
        Bundle args = new Bundle();
        args.putParcelable("config", config);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_cityapi_map, container, false);

        // Obtain the SupportMapFragment and get notified when the map is ready to be used.
        SupportMapFragment mapFragment = (SupportMapFragment) getChildFragmentManager().findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
        return view;
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {

        // Retrieve and use the map configuration passed to the fragment
        if (getArguments() != null && getArguments().containsKey("config")) {
            CityAPIMapConfig mapConfig = getArguments().getParcelable("config");
            if (mapConfig != null) {
                // Move the camera to the specified location
                LatLng location = new LatLng(mapConfig.getLatitude(), mapConfig.getLongitude());
                googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(location, mapConfig.getZoomLevel()));

                // Optionally, adding a marker at the location
                googleMap.addMarker(new MarkerOptions().position(location).title("Marker in Location"));
            }
        }

        // Additional map settings if necessary
        googleMap.getUiSettings().setZoomControlsEnabled(true);
        googleMap.getUiSettings().setAllGesturesEnabled(true);
    }
}
