package com.evertisky.CityAPI;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;

import com.evertisky.uamcitytemplatev2.R;


public class CityAPISectorDetailFragment extends Fragment {
    private SectorUseCaseAdapter adapter;
    private SectorViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_sector_use_case, container, false);
        viewModel = new ViewModelProvider(this).get(SectorViewModel.class);

        setupRecyclerView(view);
        observeSectorUpdates();
        return view;
    }

    private void setupRecyclerView(View view) {
        RecyclerView recyclerView = view.findViewById(R.id.sectorAPIListRecyclerView);
        adapter = new SectorUseCaseAdapter();
        recyclerView.setAdapter(adapter);
    }

    private void observeSectorUpdates() {
        // Assuming SectorViewModel is set up to fetch sector data
        viewModel.getSectorData().observe(getViewLifecycleOwner(), data -> {
            // Update your adapter here with new data
            adapter.updateData(data);
        });
    }
}
