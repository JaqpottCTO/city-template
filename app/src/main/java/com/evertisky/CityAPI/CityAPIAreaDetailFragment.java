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

public class CityAPIAreaDetailFragment extends Fragment {
    private RecyclerView detailsRecyclerView;
    private CityAPIAreaDetailAdapter adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_cityapi_area_detail, container, false);

        // Initialize the RecyclerView
        detailsRecyclerView = view.findViewById(R.id.detailsRecyclerView);
        detailsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Initialize the adapter with dummy data for display purposes
        adapter = new CityAPIAreaDetailAdapter();
        adapter.submitList(CityAPIDummyData.getCityAPIDummyAreaDetails());
        detailsRecyclerView.setAdapter(adapter);

        return view;
    }
}
