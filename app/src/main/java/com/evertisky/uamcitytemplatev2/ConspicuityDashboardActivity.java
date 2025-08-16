package com.evertisky.uamcitytemplatev2;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class ConspicuityDashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_conspicuity_dashboard);

        CardView cityApiDashboard = findViewById(R.id.cityApiDashboardCard);
        // Other cards can be defined here

        cityApiDashboard.setOnClickListener(v -> navigateToCityApiDashboard());
        // Set onClickListeners for other cards here
    }

    private void navigateToCityApiDashboard() {
        Intent intent = new Intent(this, com.evertisky.CityAPI.CityAPIDashboardActivity.class);
        startActivity(intent);
    }

    // Methods to navigate to other activities can be defined here
}

