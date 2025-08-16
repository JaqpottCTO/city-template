package com.evertisky.uamcitytemplatev2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class OwnershipModelActivity extends AppCompatActivity implements OwnershipModelAdapter.OnItemClickListener {
    private ArrayList<OwnershipModel> ownershipModels;
    private OwnershipModelViewModel viewModel;
    private VertiportModel selectedVertiport;
    private FATOModel selectedFATO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ownership_model);

        // Register OnBackPressedCallback
        OnBackPressedDispatcher onBackPressedDispatcher = getOnBackPressedDispatcher();
        onBackPressedDispatcher.addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // Your custom behavior on back button press if needed
                // For example, dismiss any dialogs or inform the user

                // Default behavior (finish the activity or pop the back stack)
                setEnabled(false);
                onBackPressedDispatcher.onBackPressed();
            }
        });

        Intent incomingIntent = getIntent();
        selectedVertiport = incomingIntent.getParcelableExtra("selectedVertiport");
        selectedFATO = incomingIntent.getParcelableExtra("selectedFATO");

        ownershipModels = generateOwnershipModels();
        RecyclerView ownershipModelRecyclerView = findViewById(R.id.ownershipModelRecyclerView);
        OwnershipModelAdapter adapter = new OwnershipModelAdapter(ownershipModels);
        ownershipModelRecyclerView.setAdapter(adapter);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        ownershipModelRecyclerView.setLayoutManager(layoutManager);
        adapter.setOnItemClickListener(this);
        viewModel = new ViewModelProvider(this).get(OwnershipModelViewModel.class);
    }

    @Override
    public void onItemClick(int position, View itemView) {
        OwnershipModel selectedOwnershipModel = ownershipModels.get(position);
        showBriefDescriptionDialog(selectedOwnershipModel, itemView);
    }

    private void showBriefDescriptionDialog(OwnershipModel ownershipModel, View itemView) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(ownershipModel.getTitle())
                .setMessage(ownershipModel.getDescription() + "\n" + ownershipModel.getDetailDescription())
                .setPositiveButton("Confirm", (dialog, which) -> showConfirmationDialog(ownershipModel, itemView))
                .setNegativeButton("Cancel", null);
        AlertDialog briefDescriptionDialog = builder.create();
        briefDescriptionDialog.show();
    }

    private void showConfirmationDialog(OwnershipModel ownershipModel, View itemView) {
        ConfirmationDialogUtils.showConfirmationDialog(
                this,
                "Confirm Selection",
                "Do you want to proceed with the selected ownership model?",
                (dialog, which) -> {
                    // Set the selected ownership model in the ViewModel
                    viewModel.setSelectedOwnershipModel(ownershipModel);

                    // Handle confirmation and proceed to CommercializationOptionsActivity
                    Intent intent = new Intent(itemView.getContext(), CommercializationOptionsActivity.class);

                    // Put the selectedOwnershipModel as an extra in the Intent
                    intent.putExtra("selectedOwnershipModel", ownershipModel);

                    // Also pass along the previously selected Vertiport and FATO, if any
                    if (selectedVertiport != null) {
                        intent.putExtra("selectedVertiport", selectedVertiport);
                    }
                    if (selectedFATO != null) {
                        intent.putExtra("selectedFATO", selectedFATO);
                    }
                    startActivity(intent);
                },
                (dialog, which) -> {
                    // Handle cancel action (if needed)
                    dialog.dismiss();
                }
        );
    }

    private ArrayList<OwnershipModel> generateOwnershipModels() {
        ArrayList<OwnershipModel> models = new ArrayList<>();

        // Populate the list with actual data
        models.add(new OwnershipModel("Single Owner Model",
                "A single entity or individual owns the entire megaplex development. This owner has complete control over the property and its management.",
                "All elements of the vertiport development would be priced and managed by the single owner."));
        models.add(new OwnershipModel("Condominium Model",
                "Individual units within the megaplex development are sold to individual owners who then own their units and a percentage of common areas.",
                "The price of each unit, shared common areas, and the management fees for maintaining common areas."));
        models.add(new OwnershipModel("Cooperative Model",
                "The megaplex development is owned by a cooperative corporation, and each unit owner is a shareholder in the corporation.",
                "Shareholders would pay for the price of their shares and also contribute to the maintenance of areas."));
        models.add(new OwnershipModel("Timeshare Model",
                "The ownership of units in the megaplex development is divided into time intervals.",
                "The price of each time interval, maintenance fees, and any costs associated with trading ownership."));
        models.add(new OwnershipModel("Fractional Ownership Model",
                "Similar to timeshare ownership, this model allows owners to purchase a fractional interest in a unit.",
                "The price of each fractional interest, maintenance fees, and the management fees for the professional management company."));
        models.add(new OwnershipModel("Hotel Model",
                "The megaplex development is owned by a hotel company, and the units are used as hotel rooms.",
                "The price of each hotel room, maintenance fees, and the cost of providing hospitality services to guests."));
        models.add(new OwnershipModel("Mixed-Use Model",
                "Combines multiple ownership models within the same megaplex development.",
                "Prices would depend on the combination of ownership models and the respective fees for each element."));

        return models;
    }
}
