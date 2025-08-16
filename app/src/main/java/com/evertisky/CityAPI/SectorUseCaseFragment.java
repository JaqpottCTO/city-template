package com.evertisky.CityAPI;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.evertisky.uamcitytemplatev2.R;


public class SectorUseCaseFragment extends Fragment {
    private static final String TAG = "SectorUseCaseFragment";
    private static final String ARG_SECTOR_ID = "sector_id";

    public SectorUseCaseFragment() {
        // Required empty public constructor
    }

    public static SectorUseCaseFragment newInstance(String sectorId) {
        SectorUseCaseFragment fragment = new SectorUseCaseFragment();
        Bundle args = new Bundle();
        args.putString(ARG_SECTOR_ID, sectorId); // Pass the sector ID
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_sector_use_case, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        if (getArguments() != null) {
            String sectorId = getArguments().getString(ARG_SECTOR_ID, "");
            fetchSectorUseCaseDetails(sectorId); // Method to fetch use case details based on sectorId
        } else {
            Log.e(TAG, "No sector ID provided");
        }
    }

    private void fetchSectorUseCaseDetails(String sectorId) {
        // Implementation to fetch sector use case details based on sectorId
        // Update UI elements or make network calls as necessary
        Log.d(TAG, "Fetching details for sector ID: " + sectorId);
        // Example: Update UI based on fetched data
    }
}
