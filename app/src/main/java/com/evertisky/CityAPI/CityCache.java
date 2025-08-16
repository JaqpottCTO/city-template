package com.evertisky.CityAPI;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CityCache {
    private Map<String, CityAPICityModel> cityCache = new HashMap<>();

    public void putCity(CityAPICityModel city) {
        cityCache.put(city.getId(), city);
    }

    public CityAPICityModel getCity(String cityId) {
        return cityCache.get(cityId);
    }

    public List<CityAPICityModel> getAllCities() {
        return new ArrayList<>(cityCache.values());
    }

    public void clear() {
        cityCache.clear();
    }
}
