package com.evertisky.CityAPI;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.List;

public class SectorViewModel extends ViewModel {
    private MutableLiveData<List<APISector>> sectorData;

    public SectorViewModel() {
        sectorData = new MutableLiveData<>();
        // Initialize your data here
    }

    public LiveData<List<APISector>> getSectorData() {
        return sectorData;
    }

    // Add methods to update sectorData as necessary
}
