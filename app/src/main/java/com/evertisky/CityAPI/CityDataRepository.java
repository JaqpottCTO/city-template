package com.evertisky.CityAPI;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;

public class CityDataRepository {
    private final CityDataSource cityDataSource;
    private final CityCache cityCache;

    public CityDataRepository(CityDataSource cityDataSource, CityCache cityCache) {
        this.cityDataSource = cityDataSource;
        this.cityCache = cityCache;
    }

    public LiveData<List<CityAPICityModel>> getCities() {
        LiveData<List<CityAPICityModel>> citiesFromDataSource = cityDataSource.getCities();

        // Assuming LiveData is being used; observe changes and cache new data
        citiesFromDataSource.observeForever(cities -> {
            for (CityAPICityModel city : cities) {
                cityCache.putCity(city);
            }
        });

        // Initially return data from the cache
        return new MutableLiveData<>(cityCache.getAllCities());
    }

    // Implement additional repository methods as needed
}
