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

public class CityAPIPublicSafetyRouteFragment extends Fragment {
    private CityAPIPublicSafetyRoutesAdapter adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cityapi_public_safety_route, container, false);

        // Setup the RecyclerView
        RecyclerView safetyRoutesRecyclerView = view.findViewById(R.id.safetyRoutesRecyclerView);
        safetyRoutesRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new CityAPIPublicSafetyRoutesAdapter();
        safetyRoutesRecyclerView.setAdapter(adapter);

        // Load safety routes and updates
        loadSafetyRoutes();

        return view;
    }

    private void loadSafetyRoutes() {
        // Placeholder for loading safety route data
        adapter.submitList(CityAPIDummyData.getCityAPIDummySafetyRoutes());
    }
}
