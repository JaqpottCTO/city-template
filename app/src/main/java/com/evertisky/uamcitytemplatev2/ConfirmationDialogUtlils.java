package com.evertisky.uamcitytemplatev2;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;

class ConfirmationDialogUtils {

    public static void showConfirmationDialog(
            Context context,
            String title,
            String message,
            DialogInterface.OnClickListener positiveListener,
            DialogInterface.OnClickListener negativeListener) {

        new AlertDialog.Builder(context)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("Confirm", positiveListener)
                .setNegativeButton("Cancel", negativeListener)
                .show();
    }
}
