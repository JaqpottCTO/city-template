package com.evertisky.CityAPI;

import java.util.ArrayList;
import java.util.List;

public class CityAPIDummyData {


// Dummy data for UAM Traffic Summary
        public static List<CityAPITrafficSummary> getCityAPIDummyTrafficSummaries() {
            List<CityAPITrafficSummary> summaries = new ArrayList<>();
            // Each summary now includes a unique ID as the first parameter
            summaries.add(new CityAPITrafficSummary("1", "City", 6, 6, 12));
            summaries.add(new CityAPITrafficSummary("2", "Sector", 4, 5, 9));
            summaries.add(new CityAPITrafficSummary("3", "Vertiport", 2, 8, 10));
            return summaries;
        }

    // Dummy data for UAM Area Details
    public static List<CityAPIAreaDetail> getCityAPIDummyAreaDetails() {
        List<CityAPIAreaDetail> areaDetails = new ArrayList<>();
        areaDetails.add(new CityAPIAreaDetail("City", "Population: 1,000,000", "Active"));
        areaDetails.add(new CityAPIAreaDetail("Sector", "Area: 250 sq km", "Planned"));
        areaDetails.add(new CityAPIAreaDetail("Vertiport", "GDP: $50 billion", "Under Construction"));
        return areaDetails;
    }
    public static List<CityAPIFlight> getCityAPIDummyFlights() {
        List<CityAPIFlight> flights = new ArrayList<>();
        flights.add(new CityAPIFlight("Flight 1", "Chicago Downtown", "Chicago O'Hare", "En Route"));
        flights.add(new CityAPIFlight("Flight 2", "Chicago Midway", "Chicago Vertiport", "Delayed"));
        flights.add(new CityAPIFlight("Flight 3", "Chicago O'Hare", "Chicago Sector 5", "Completed"));
        return flights;
    }

    // Dummy data for Public Safety Routes
    public static List<CityAPIPublicSafetyRoute> getCityAPIDummySafetyRoutes() {
        List<CityAPIPublicSafetyRoute> safetyRoutes = new ArrayList<>();
        safetyRoutes.add(new CityAPIPublicSafetyRoute("1", "Route A - Clear"));
        safetyRoutes.add(new CityAPIPublicSafetyRoute("2", "Route B - Minor Delays"));
        safetyRoutes.add(new CityAPIPublicSafetyRoute("3", "Route C - Closed for Maintenance"));
        return safetyRoutes;
    }

    // Dummy data for Commercial Activities
    public static List<CityAPICommercialActivity> getCityAPIDummyCommercialActivities() {
        List<CityAPICommercialActivity> activities = new ArrayList<>();
        activities.add(new CityAPICommercialActivity("1", "Tech Expo at Convention Center"));
        activities.add(new CityAPICommercialActivity("2", "Food Festival at Riverfront Park"));
        activities.add(new CityAPICommercialActivity("3", "Art Show in Downtown Gallery"));
        return activities;
    }
    // Method to get dummy updates for demonstration or testing
    public static List<CityAPIUpdate> getCityAPIDummyUpdates() {
        List<CityAPIUpdate> updates = new ArrayList<>();
        updates.add(new CityAPIUpdate("1", "Traffic is smooth on all major routes."));
        updates.add(new CityAPIUpdate("2", "Increased activity near downtown."));
        updates.add(new CityAPIUpdate("3", "Weather alert for heavy rain this evening."));
        return updates;
    }
}