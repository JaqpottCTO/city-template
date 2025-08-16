package com.evertisky.uamcitytemplatev2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class CommercializationOptionsActivity extends AppCompatActivity {

    private ArrayList<CommercializationOption> options;
    private CommercializationOptionsAdapter optionsAdapter;
    private CommercializationViewModel commercializationViewModel;

    private VertiportModel selectedVertiport;
    private FATOModel selectedFATO;
    private OwnershipModel selectedOwnershipModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Intent incomingIntent = getIntent();
        selectedVertiport = incomingIntent.getParcelableExtra("selectedVertiport");
        selectedFATO = incomingIntent.getParcelableExtra("selectedFATO");
        selectedOwnershipModel = incomingIntent.getParcelableExtra("selectedOwnershipModel");
        ArrayList<CommercializationOption> selectedCommercializationOptions = incomingIntent.getParcelableArrayListExtra("selectedCommercializationOptions");
        FundingModel selectedFundingModel = (FundingModel) incomingIntent.getSerializableExtra("selectedFundingModel");

        com.evertisky.uamcitytemplatev2.databinding.ActivityCommercializationOptionsBinding binding = DataBindingUtil.setContentView(this, R.layout.activity_commercialization_options);

        commercializationViewModel = new ViewModelProvider(this).get(CommercializationViewModel.class);
        binding.setViewModel(commercializationViewModel);
        binding.setLifecycleOwner(this);

        options = generateCommercializationOptions();

        RecyclerView optionsRecyclerView = binding.optionsRecyclerView;
        optionsAdapter = new CommercializationOptionsAdapter(options);
        optionsRecyclerView.setAdapter(optionsAdapter);

        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        optionsRecyclerView.setLayoutManager(layoutManager);

        FloatingActionButton selectButton = binding.selectButton;
        selectButton.setOnClickListener(v -> showConfirmationDialog());

        Log.d("ConfirmationActivity", "Selected Vertiport: " + (selectedVertiport != null ? selectedVertiport.toString() : "null"));
        Log.d("ConfirmationActivity", "Selected FATO: " + (selectedFATO != null ? selectedFATO.toString() : "null"));
        Log.d("ConfirmationActivity", "Selected Ownership Model: " + (selectedOwnershipModel != null ? selectedOwnershipModel.toString() : "null"));
        Log.d("ConfirmationActivity", "Selected Commercialization Option: " + (selectedCommercializationOptions != null ? selectedCommercializationOptions.toString() : "null"));
        Log.d("ConfirmationActivity", "Selected Funding: " + (selectedFundingModel != null ? selectedFundingModel.toString() : "null"));
    }

    private ArrayList<CommercializationOption> generateCommercializationOptions() {
        ArrayList<CommercializationOption> options = new ArrayList<>();

        options.add(new CommercializationOption(
                "Terminal Building",
                "Building that houses the administrative offices, waiting area, and amenities for passengers.",
                "$5-10 million"
        ));

        options.add(new CommercializationOption(
                "Aircraft and Passenger Parking",
                "Parking spaces for the aircraft and passengers.",
                "$1-5 million"
        ));

        options.add(new CommercializationOption(
                "Branding and Advertising",
                "Marketing efforts to promote the vertiport and attract customers.",
                "$500,000 - $1 million"
        ));

        options.add(new CommercializationOption(
                "Retail Shops",
                "Shops that sell products to passengers and visitors.",
                "$100,000 - $500,000 per shop"
        ));

        options.add(new CommercializationOption(
                "FATOs (Flight Operations and Technical Operations)",
                "Flight operations and technical operations facilities.",
                "$500,000 - $1 million"
        ));

        options.add(new CommercializationOption(
                "Cargo Hold Area",
                "Storage space for cargo and luggage.",
                "$500,000 - $1 million"
        ));

        options.add(new CommercializationOption(
                "Charging Stations",
                "Charging stations for electric aircraft.",
                "$50,000 - $100,000 per station"
        ));

        return options;
    }

    private void showConfirmationDialog() {
        StringBuilder selectedOptions = new StringBuilder();
        for (int position : optionsAdapter.getSelectedPositions()) {
            if (position >= 0 && position < options.size()) {
                selectedOptions.append(options.get(position).getName()).append("\n");
            }
        }

        commercializationViewModel.setSelectedCommercializationOptions(optionsAdapter.getSelectedItems());

        ConfirmationDialogUtils.showConfirmationDialog(
                this,
                "Confirm Selections",
                "Selected Options:\n" + selectedOptions,
                (dialog, which) -> {
                    Intent intent = new Intent(CommercializationOptionsActivity.this, FundingModelsActivity.class);
                    intent.putExtra("selectedVertiport", selectedVertiport);
                    intent.putExtra("selectedFATO", selectedFATO);
                    intent.putExtra("selectedOwnership", selectedOwnershipModel);
                    intent.putExtra("selectedCommercializationOptions", optionsAdapter.getSelectedItems());

                    startActivity(intent);
                },
                null
        );
    }
}
