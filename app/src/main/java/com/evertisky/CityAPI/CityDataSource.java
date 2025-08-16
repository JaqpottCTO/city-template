package com.evertisky.CityAPI;

import androidx.lifecycle.LiveData;

import java.util.List;

public interface CityDataSource {
    LiveData<List<CityAPICityModel>> getCities();
    // Add other data operations as needed, for example:
    // LiveData<City> getCity(String cityId);
}
