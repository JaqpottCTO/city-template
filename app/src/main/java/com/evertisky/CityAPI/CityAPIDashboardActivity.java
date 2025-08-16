package com.evertisky.CityAPI;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentContainerView;

import com.evertisky.uamcitytemplatev2.R;

public class CityAPIDashboardActivity extends AppCompatActivity {

        @Override
        protected void onCreate(Bundle savedInstanceState) {
                super.onCreate(savedInstanceState);
                setContentView(R.layout.activity_city_api_dashboard);
                setTitle("UAM City API Dashboard");

                if (savedInstanceState == null) {
                        // Manually find each FragmentContainerView by ID
                        FragmentContainerView overlayControllerFragmentContainer = findViewById(R.id.overlayControllerFragmentContainer);
                        FragmentContainerView trafficSummaryCityFragmentContainer = findViewById(R.id.trafficSummaryCityFragmentContainer);
                        FragmentContainerView trafficSummarySectorFragmentContainer = findViewById(R.id.trafficSummarySectorFragmentContainer);
                        FragmentContainerView trafficSummaryVertiportFragmentContainer = findViewById(R.id.trafficSummaryVertiportFragmentContainer);
                        FragmentContainerView areaDetailFragmentContainer = findViewById(R.id.areaDetailFragmentContainer);
                        FragmentContainerView mapFragmentContainer = findViewById(R.id.mapFragmentContainer);
                        FragmentContainerView intimeViewFragmentContainer = findViewById(R.id.intimeViewFragmentContainer);
                        FragmentContainerView commercialActivityFragmentContainer = findViewById(R.id.commercialActivityFragmentContainer);
                        FragmentContainerView publicSafetyRouteFragmentContainer = findViewById(R.id.publicSafetyRouteFragmentContainer);

                        getSupportFragmentManager().beginTransaction()
                                .replace(overlayControllerFragmentContainer.getId(), new CityAPIOverlayControllerFragment())
                                .replace(trafficSummaryCityFragmentContainer.getId(), new CityAPICityTrafficSummaryFragment())
                                .replace(trafficSummarySectorFragmentContainer.getId(), new CityAPISectorTrafficSummaryFragment())
                                .replace(trafficSummaryVertiportFragmentContainer.getId(), new CityAPIVertiportTrafficSummaryFragment())
                                .replace(areaDetailFragmentContainer.getId(), new CityAPIAreaDetailFragment())
                                .replace(mapFragmentContainer.getId(), new CityAPIMapFragment())
                                .replace(intimeViewFragmentContainer.getId(), new CityAPIIntimeViewFragment())
                                .replace(commercialActivityFragmentContainer.getId(), new CityAPICommercialActivityFragment())
                                .replace(publicSafetyRouteFragmentContainer.getId(), new CityAPIPublicSafetyRouteFragment())
                                .commit();
                }
        }
}
