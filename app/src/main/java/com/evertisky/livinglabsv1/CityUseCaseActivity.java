package com.evertisky.livinglabsv1;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.evertisky.uamcitytemplatev2.R;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CityUseCaseActivity extends AppCompatActivity {
    private DatabaseReference mDatabase;
    private Spinner citySpinner;
    private LineChart chart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_city_use_case);

        mDatabase = FirebaseDatabase.getInstance().getReference();
        initializeUIComponents();
    }

    private void initializeUIComponents() {
        citySpinner = findViewById(R.id.citySpinner);
        Spinner sectorSpinner = findViewById(R.id.sectorSpinner);
        Spinner useCaseSpinner = findViewById(R.id.useCaseSpinner);
        chart = findViewById(R.id.chart);

        setupSpinners();
        setupChart();
    }

    private void setupSpinners() {
        ArrayAdapter<CharSequence> cityAdapter = ArrayAdapter.createFromResource(this,
                R.array.cities_array, android.R.layout.simple_spinner_item);
        cityAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        citySpinner.setAdapter(cityAdapter);

        // Repeat setup for sectorSpinner and useCaseSpinner with respective data
    }

    private void setupChart() {
        List<Entry> entries = new ArrayList<>();
        // Assuming data setup for chart, replace with actual data logic

        LineDataSet dataSet = new LineDataSet(entries, "Dataset Label");
        LineData lineData = new LineData(dataSet);
        chart.setData(lineData);
        chart.invalidate(); // Refresh chart
    }

    public void addOrUpdateStakeholderData(@NonNull String stakeholderId, @NonNull Map<String, Object> stakeholderData) {
        mDatabase.child("Stakeholders").child(stakeholderId).setValue(stakeholderData);
        // Add success and error listeners as necessary
    }

    private void setupCategorySpinner() {
        Spinner categorySpinner = findViewById(R.id.categorySpinner);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.categories_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        categorySpinner.setAdapter(adapter);

        categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                // Handle item selection
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // Handle no selection
            }
        });
    }
}
