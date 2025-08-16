package com.evertisky.CityAPI;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter for ViewPager2 that manages the fragments for each sector's use case.
 * Recommended to rename this class to SectorUseCasePagerAdapter to reflect its purpose.
 */
public class SectorUseCasePagerAdapter extends FragmentStateAdapter {

    private List<APISector> sectors;

    /**
     * Constructor to initialize with FragmentActivity and a list of sectors.
     * @param fragmentActivity The activity hosting the ViewPager2.
     * @param sectors The initial list of sectors to be displayed.
     */
    public SectorUseCasePagerAdapter(@NonNull FragmentActivity fragmentActivity, List<APISector> sectors) {
        super(fragmentActivity);
        this.sectors = sectors;
    }

    /**
     * Optional: Constructor that initializes with an empty sectors list.
     * @param fragmentActivity The activity hosting the ViewPager2.
     */
    public SectorUseCasePagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.sectors = new ArrayList<>(); // Initialize with an empty list
    }

    /**
     * Updates the list of sectors and notifies the adapter of the data change.
     * @param sectors The new list of sectors.
     */
    public void setSectors(List<APISector> sectors) {
        this.sectors = sectors;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        // Create and return a new instance of SectorUseCaseFragment for the given position.
        // Assumes that SectorUseCaseFragment can be instantiated with a sector's ID.
        return SectorUseCaseFragment.newInstance(sectors.get(position).getId());
    }

    @Override
    public int getItemCount() {
        // Return the total number of sectors.
        return sectors.size();
    }
}

