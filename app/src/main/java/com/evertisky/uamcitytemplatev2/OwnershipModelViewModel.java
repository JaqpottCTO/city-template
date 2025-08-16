package com.evertisky.uamcitytemplatev2;

import androidx.lifecycle.ViewModel;

public class OwnershipModelViewModel extends ViewModel {
    private OwnershipModel selectedOwnershipModel;

    public void setSelectedOwnershipModel(OwnershipModel ownershipModel) {
        this.selectedOwnershipModel = ownershipModel;
    }

    public OwnershipModel getSelectedOwnershipModel() {
        return selectedOwnershipModel;
    }
}

