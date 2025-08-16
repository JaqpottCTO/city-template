package com.evertisky.uamcitytemplatev2;

import android.util.Log;

import androidx.lifecycle.ViewModel;

import java.util.ArrayList;

public class ConfirmationViewModel extends ViewModel {
    private VertiportModel selectedVertiport;
    private FATOModel selectedFATO;
    private OwnershipModel selectedOwnershipModel;
    private final ArrayList<CommercializationOption> selectedCommercializationOptions;
    private FundingModel selectedFundingModel;

    // Add a constructor to set all selected data
    public ConfirmationViewModel(
            VertiportModel selectedVertiport,
            FATOModel selectedFATO,
            OwnershipModel selectedOwnershipModel,
            ArrayList<CommercializationOption> commercializationOptionArrayList,
            FundingModel selectedFundingModel) {
        this.selectedVertiport = selectedVertiport;
        this.selectedFATO = selectedFATO;
        this.selectedOwnershipModel = selectedOwnershipModel;
        this.selectedCommercializationOptions = commercializationOptionArrayList;
        this.selectedFundingModel = selectedFundingModel;
    }

    public void setSelectedVertiport(VertiportModel selectedVertiport) {
        this.selectedVertiport = selectedVertiport;
    }

    public VertiportModel getSelectedVertiport() {
        return selectedVertiport;
    }

    public void setSelectedFATO(FATOModel selectedFATO) { // Renamed for consistency
        this.selectedFATO = selectedFATO;
    }

    public FATOModel getSelectedFATO() { // Renamed for consistency
        return selectedFATO;
    }

    public void setSelectedOwnershipModel(OwnershipModel selectedOwnershipModel) {
        this.selectedOwnershipModel = selectedOwnershipModel;
    }

    public OwnershipModel getSelectedOwnershipModel() {
        return selectedOwnershipModel;
    }

    public ArrayList<CommercializationOption> getSelectedCommercializationOptions() {
        return selectedCommercializationOptions;
    }

    public void setSelectedFundingModel(FundingModel selectedFundingModel) {
        this.selectedFundingModel = selectedFundingModel;
    }

    public FundingModel getSelectedFundingModel() {
        return selectedFundingModel;
    }

    public void logSelectedData() {
        Log.d("ConfirmationViewModel", "Selected Vertiport: " + (selectedVertiport != null ? selectedVertiport.toString() : "null"));
        Log.d("ConfirmationViewModel", "Selected FATO: " + (selectedFATO != null ? selectedFATO.toString() : "null"));
        Log.d("ConfirmationViewModel", "Selected Ownership: " + (selectedOwnershipModel != null ? selectedOwnershipModel.toString() : "null"));
        Log.d("ConfirmationViewModel", "Selected Commercialization Option: " + (selectedCommercializationOptions != null ? selectedCommercializationOptions.toString() : "null"));
        Log.d("ConfirmationViewModel", "Selected Funding: " + (selectedFundingModel != null ? selectedFundingModel.toString() : "null"));
    }
}
