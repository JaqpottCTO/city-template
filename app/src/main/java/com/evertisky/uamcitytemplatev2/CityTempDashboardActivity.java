package com.evertisky.uamcitytemplatev2;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.evertisky.livinglabsv1.CityUseCaseActivity;

public class CityTempDashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard_citytemp);

        CardView cityUseCase = findViewById(R.id.cityUseCaseCard);
        CardView cityGranularity = findViewById(R.id.cityGranularityCard);
        CardView cityEConspicuity = findViewById(R.id.eConspicuityCard);

        cityUseCase.setOnClickListener(v -> navigateToCityUseCase());
        cityGranularity.setOnClickListener(v -> navigateToCityGranularity());
        cityEConspicuity.setOnClickListener(v -> navigateToConspicuity());
    }

    private void navigateToCityUseCase() {
        // Intent to navigate to CityUseCaseActivity
        Intent intent = new Intent(this, CityUseCaseActivity.class);
        startActivity(intent);
    }


    private void navigateToCityGranularity() {

    }

    private void navigateToConspicuity() {
        // Intent to navigate to ConspicuityDashboardActivity
        Intent intent = new Intent(this, ConspicuityDashboardActivity.class);
        startActivity(intent);
    }

}
