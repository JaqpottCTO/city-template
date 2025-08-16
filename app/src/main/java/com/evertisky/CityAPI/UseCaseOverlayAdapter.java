package com.evertisky.CityAPI;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import java.util.ArrayList;
import java.util.List;

public class UseCaseOverlayAdapter extends FragmentStateAdapter {

    private List<APISector> sectors;
    private List<UseCase> useCases = new ArrayList<>();

    // Single, proper constructor to initialize with FragmentActivity and sectors data
    public UseCaseOverlayAdapter(@NonNull Context fragmentActivity, List<UseCase> sectors) {
        super((FragmentActivity) fragmentActivity);
        this.useCases = sectors; // Initialize with provided sectors data
    }

    public void setSectors(List<APISector> sectors) {
        this.sectors = sectors;
        notifyDataSetChanged();
    }

    // Method to update useCases data
    public void setUseCases(List<UseCase> useCases) {
        this.useCases = useCases;
        notifyDataSetChanged(); // Notify the adapter that the data set has changed
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        // Create and return a new instance of SectorUseCaseFragment for the use case at 'position'
        // Ensure you have a method in SectorUseCaseFragment to instantiate with use case data
        return SectorUseCaseFragment.newInstance(useCases.get(position).getId()); // Assuming getId() returns a String identifier
    }

    @Override
    public int getItemCount() {
        return useCases.size(); // Return the size of useCases list
    }
}