package com.evertisky.uamcitytemplatev2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.evertisky.uamcitytemplatev2.databinding.ActivityConfirmationBinding;

import java.util.ArrayList;

public class ConfirmationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityConfirmationBinding binding = ActivityConfirmationBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Retrieve selected data from previous activities
        VertiportModel selectedVertiport = getIntent().getParcelableExtra("selectedVertiport");
        FATOModel selectedFATO = getIntent().getParcelableExtra("selectedFATO");
        OwnershipModel selectedOwnershipModel = getIntent().getParcelableExtra("selectedOwnership");
        ArrayList<CommercializationOption> selectedCommercializationOptions = getIntent().getParcelableArrayListExtra("selectedCommercializationOptions");
        FundingModel selectedFundingModel = getIntent().getParcelableExtra("selectedFundingModel");

        // Create a list of ConfirmationViewModel with the selected data
        ArrayList<ConfirmationViewModel> confirmationViewModels = new ArrayList<>();

        ConfirmationViewModel viewModel = new ConfirmationViewModel(
                selectedVertiport,
                selectedFATO,
                selectedOwnershipModel,
                selectedCommercializationOptions,
                selectedFundingModel
        );
        confirmationViewModels.add(viewModel);  // This line should be here

        // Set up RecyclerView and adapter to display the selected data
        RecyclerView confirmationRecyclerView = binding.confirmationRecyclerView;

        // Initialize the adapter with confirmationViewModels
        ConfirmationAdapter adapter = new ConfirmationAdapter(confirmationViewModels);
        confirmationRecyclerView.setAdapter(adapter);

        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        confirmationRecyclerView.setLayoutManager(layoutManager);

        // Handle confirm button click
        Button confirmButton = binding.confirmButton;
        confirmButton.setOnClickListener(v -> {
            // TODO: Implement confirmation logic
            Toast.makeText(ConfirmationActivity.this, "Selections Confirmed!", Toast.LENGTH_SHORT).show();
            // Navigate to the next screen if required
        });
        viewModel.logSelectedData();

        // Handle go back button click
        Button goBackButton = binding.goBackButton;
        goBackButton.setOnClickListener(v -> {
            // Return to the previous activity
            finish();
        });
    }
}
