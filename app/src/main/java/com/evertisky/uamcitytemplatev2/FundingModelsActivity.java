package com.evertisky.uamcitytemplatev2;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class FundingModelsActivity extends AppCompatActivity {

    private List<FundingModel> fundingModels;  // Changed from ArrayList to List for flexibility
    private Intent incomingIntent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_funding_model);

        // Retrieve prior selections from incoming Intent
        incomingIntent = getIntent();

        // Initialize your fundingModels ArrayList with actual data
        fundingModels = new ArrayList<>();
        fundingModels.add(new FundingModel("Package A", "General Obligation Bonds", "Detailed description of Package A..."));
        fundingModels.add(new FundingModel("Package B", "General Vertiport Revenue Bonds", "Detailed description of Package B..."));
        fundingModels.add(new FundingModel("Package C", "Special Facility Bonds", "Detailed description of Package C..."));
        fundingModels.add(new FundingModel("Package D", "State Grants and Loans", "Detailed description of Package D..."));
        fundingModels.add(new FundingModel("Package E", "Local Government Support", "Detailed description of Package E..."));
        fundingModels.add(new FundingModel("Package F", "Urban Air Mobility Vertiport Development Finance Program", "Detailed description of Package F..."));
        fundingModels.add(new FundingModel("Package G", "Other Federal Funding Programs", "Detailed description of Package G..."));
        fundingModels.add(new FundingModel("Package H", "Public-Private Partnerships (PPPs)", "Detailed description of Package H..."));
        fundingModels.add(new FundingModel("Package I", "Full Privatization", "Detailed description of Package I..."));

        RecyclerView fundingModelRecyclerView = findViewById(R.id.fundingModelRecyclerView);
        FundingModelAdapter adapter = new FundingModelAdapter((ArrayList<FundingModel>) fundingModels);
        fundingModelRecyclerView.setAdapter(adapter);
        fundingModelRecyclerView.setLayoutManager(new LinearLayoutManager(this));  // Inline setting layout manager

        // Set click listener for each funding model item
        adapter.setOnItemClickListener(this::handleItemClick);
    }

    private void handleItemClick(int position) {
        FundingModel selectedFundingModel = fundingModels.get(position);

        // Show a confirmation dialog before proceeding
        ConfirmationDialogUtils.showConfirmationDialog(
                this,
                selectedFundingModel.getTitle(),
                selectedFundingModel.getFullDescription(),
                (dialog, which) -> handleDialogConfirmation(selectedFundingModel),
                null
        );
    }

    private void handleDialogConfirmation(FundingModel selectedFundingModel) {
        Intent intent = new Intent(FundingModelsActivity.this, ConfirmationActivity.class);
        intent.putExtra("selectedFundingModel", selectedFundingModel);

        // Corrected keys used for retrieving Prior Selections
        VertiportModel selectedVertiport = incomingIntent.getParcelableExtra("selectedVertiport");
        FATOModel selectedFATO = incomingIntent.getParcelableExtra("selectedFATO");
        OwnershipModel selectedOwnership = incomingIntent.getParcelableExtra("OwnershipModel");
        CommercializationOption selectedCommercialization = incomingIntent.getParcelableExtra("CommercializationOption");  // Corrected key

        intent.putExtra("selectedVertiport", selectedVertiport);
        intent.putExtra("selectedFATO", selectedFATO);
        intent.putExtra("OwnershipModel", selectedOwnership);
        intent.putExtra("CommercializationOption", (Parcelable) selectedCommercialization);

        startActivity(intent);
    }
}
