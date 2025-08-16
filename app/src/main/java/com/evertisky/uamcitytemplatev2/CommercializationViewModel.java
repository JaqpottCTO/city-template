package com.evertisky.uamcitytemplatev2;

import androidx.lifecycle.ViewModel;

import java.util.ArrayList;

public class CommercializationViewModel extends ViewModel {
    private ArrayList<CommercializationOption> selectedCommercializationOptions;

    public ArrayList<CommercializationOption> getSelectedCommercializationOptions() {
        return selectedCommercializationOptions;
    }
    public CommercializationViewModel() {
        this.selectedCommercializationOptions = new ArrayList<>();
    }

    public void setSelectedCommercializationOptions(ArrayList<CommercializationOption> commercializationOptions) {
        this.selectedCommercializationOptions = commercializationOptions;
    }
}
