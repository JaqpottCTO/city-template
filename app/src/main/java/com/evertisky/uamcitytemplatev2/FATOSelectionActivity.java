package com.evertisky.uamcitytemplatev2;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Objects;

public class FATOSelectionActivity extends AppCompatActivity {

    private ArrayList<FATOModel> fatoModels;
    private FATOModel selectedFATO;
    private VertiportModel selectedVertiport;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fato_selection);

        // Initialize the RecyclerView
        RecyclerView fatoRecyclerView = findViewById(R.id.fatoRecyclerView);
        fatoModels = generateFATOModels();

        // Modified this line to include the listener
        FATOModelAdapter adapter = new FATOModelAdapter(fatoModels, position -> {
            FATOModel selectedModel = fatoModels.get(position);
            selectedModel.setSelected(!selectedModel.isSelected());

            if (selectedModel.isSelected()) {
                Objects.requireNonNull(Objects.requireNonNull(fatoRecyclerView.getLayoutManager()).findViewByPosition(position)).setBackgroundResource(R.drawable.selected_item_background);
                selectedFATO = selectedModel;
                navigateToOwnershipModelActivity();
            } else {
                Objects.requireNonNull(Objects.requireNonNull(fatoRecyclerView.getLayoutManager()).findViewByPosition(position)).setBackgroundResource(R.drawable.normal_item_background);
            }
        });

        fatoRecyclerView.setAdapter(adapter);
        fatoRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Retrieve the previously selected VertiportModel from MainActivity
        Intent intent = getIntent();
        if (intent.hasExtra("selectedVertiport")) {
            selectedVertiport = (VertiportModel) intent.getSerializableExtra("selectedVertiport");
        }
    }

    private ArrayList<FATOModel> generateFATOModels() {
        ArrayList<FATOModel> models = new ArrayList<>();
        models.add(new FATOModel("FATO 1", "One FATO"));
        models.add(new FATOModel("FATO 2", "Three FATOs"));
        models.add(new FATOModel("FATO 3", "Six FATOs"));
        models.add(new FATOModel("FATO 4", "10 FATOs"));
        models.add(new FATOModel("FATO 5", "12 FATOs"));

        return models;
    }

    private void navigateToOwnershipModelActivity() {
        // Create a new Intent to start OwnershipModelActivity
        Intent intent = new Intent(this, OwnershipModelActivity.class);

        // Pass both the selected FATO and the previously selected Vertiport
        intent.putExtra("selectedFATO", selectedFATO);
        intent.putExtra("selectedVertiport", selectedVertiport);

        startActivity(intent);
    }
}
