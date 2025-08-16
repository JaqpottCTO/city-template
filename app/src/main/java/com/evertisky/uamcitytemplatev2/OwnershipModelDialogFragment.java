package com.evertisky.uamcitytemplatev2;

import android.app.Dialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

public class OwnershipModelDialogFragment extends DialogFragment {
    private static final String ARG_TITLE = "title";
    private static final String ARG_DESCRIPTION = "description";

    public static OwnershipModelDialogFragment newInstance(String title, String description) {
        OwnershipModelDialogFragment fragment = new OwnershipModelDialogFragment();
        Bundle args = new Bundle();
        args.putString(ARG_TITLE, title);
        args.putString(ARG_DESCRIPTION, description);
        fragment.setArguments(args);
        return fragment;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Bundle args = getArguments();
        String title = args.getString(ARG_TITLE);
        String description = args.getString(ARG_DESCRIPTION);

        AlertDialog.Builder builder = new AlertDialog.Builder(requireActivity());
        builder.setTitle(title)
                .setMessage(description)
                .setPositiveButton("Close", (dialog, id) -> dialog.dismiss());

        return builder.create();
    }
}
