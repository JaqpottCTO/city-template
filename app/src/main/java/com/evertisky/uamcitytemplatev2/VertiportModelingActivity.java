package com.evertisky.uamcitytemplatev2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Objects;


interface RecyclerViewInterface {
    void onItemClick(int position);
}
public class VertiportModelingActivity extends AppCompatActivity implements VertiportAdapter.OnItemClickListener {

    private ArrayList<VertiportModel> vertiportModels;
    private VertiportModel selectedVertiport;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vertiport_modeling);

        RecyclerView vertiportRecyclerView = findViewById(R.id.vertiportRecyclerView);
        vertiportModels = generateVertiportModels();

        VertiportAdapter adapter = new VertiportAdapter(vertiportModels, this);
        vertiportRecyclerView.setAdapter(adapter);
        vertiportRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter.setOnItemClickListener(this);
    }

    @Override
    public void onItemClick(int position) {
        try {
            VertiportModel selectedModel = vertiportModels.get(position);
            selectedModel.setSelected(!selectedModel.isSelected());

            RecyclerView vertiportRecyclerView = null;
            RecyclerView.LayoutManager layoutManager = Objects.requireNonNull(vertiportRecyclerView.getLayoutManager());
            if (selectedModel.isSelected()) {
                Objects.requireNonNull(layoutManager.findViewByPosition(position)).setBackgroundResource(R.drawable.selected_item_background);

                selectedVertiport = selectedModel;  // Store the selected Vertiport
                navigateToFATOSelectionActivity();  // Navigate to FATOSelectionActivity
            } else {
                Objects.requireNonNull(layoutManager.findViewByPosition(position)).setBackgroundResource(R.drawable.normal_item_background);
            }
        } catch (Exception e) {
            Log.e("VertiportModelingActivity", "Error in handling vertiport selection", e);
        }
    }

    private ArrayList<VertiportModel> generateVertiportModels() {
        ArrayList<VertiportModel> models = new ArrayList<>();
        models.add(new VertiportModel("Commuter", "Unique to commuters...", "Short description 1", 2, 12));
        models.add(new VertiportModel("Cargo", "Unique to logistics...", "Short description 2", 3, 12));
        models.add(new VertiportModel("Retail", "Specific to businesses...", "Short description 3", 2, 12));
        models.add(new VertiportModel("Delivery", "Unique to Last Delivery...", "Short description 4", 1, 12));
        models.add(new VertiportModel("Global", "Unique to Experience...", "Short description 5", 3, 12));
        return models;
    }

    private void navigateToFATOSelectionActivity() {
        try {
            Intent intent = new Intent(VertiportModelingActivity.this, FATOSelectionActivity.class);
            intent.putExtra("selectedVertiport", selectedVertiport);
            startActivity(intent);
        } catch (Exception e) {
            Log.e("VertiportModelingActivity", "Error in navigating to FATOSelectionActivity", e);
        }
    }
}
