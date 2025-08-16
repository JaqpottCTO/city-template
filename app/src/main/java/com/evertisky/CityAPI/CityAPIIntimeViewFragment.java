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

public class CityAPIIntimeViewFragment extends Fragment {
    private RecyclerView updatesRecyclerView;
    private CityAPIUpdateAdapter adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_cityapi_intime_view, container, false);

        // Setup the RecyclerView to display the updates
        updatesRecyclerView = view.findViewById(R.id.updatesRecyclerView);
        updatesRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new CityAPIUpdateAdapter(); // Initialize with CityAPIUpdateAdapter
        updatesRecyclerView.setAdapter(adapter);

        // Load updates - This method fetches data and updates the adapter
        loadUpdates();

        return view;
    }

    private void loadUpdates() {
        // Fetch the dummy data for updates and submit it to the adapter
        adapter.submitList(CityAPIDummyData.getCityAPIDummyUpdates());
    }
}
