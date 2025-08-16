package com.evertisky.uamcitytemplatev2;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.evertisky.uamcitytemplatev2.databinding.ItemConfirmationBinding;

import java.util.ArrayList;

public class ConfirmationAdapter extends RecyclerView.Adapter<ConfirmationAdapter.ViewHolder> {
    private final ArrayList<ConfirmationViewModel> confirmationViewModels;

    public ConfirmationAdapter(ArrayList<ConfirmationViewModel> confirmationViewModels) {
        this.confirmationViewModels = confirmationViewModels;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemConfirmationBinding binding = ItemConfirmationBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ConfirmationViewModel viewModel = confirmationViewModels.get(position);
        holder.bind(viewModel);
    }

    @Override
    public int getItemCount() {
        return confirmationViewModels != null ? confirmationViewModels.size() : 0; // Added null safety check
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemConfirmationBinding binding;

        public ViewHolder(@NonNull ItemConfirmationBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(ConfirmationViewModel viewModel) {
            binding.setViewModel(viewModel);
            // Execute bindings immediately to refresh the UI
            binding.executePendingBindings();
        }
    }
}
