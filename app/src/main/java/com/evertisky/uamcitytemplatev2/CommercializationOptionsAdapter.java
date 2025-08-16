package com.evertisky.uamcitytemplatev2;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.evertisky.uamcitytemplatev2.databinding.ItemCommercializationOptionBinding;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class CommercializationOptionsAdapter extends RecyclerView.Adapter<CommercializationOptionsAdapter.ViewHolder> {

    private final ArrayList<CommercializationOption> options;
    private final Set<Integer> selectedPositions = new HashSet<>();

    public CommercializationOptionsAdapter(ArrayList<CommercializationOption> options) {
        this.options = options;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Use data binding to inflate the layout
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        ItemCommercializationOptionBinding binding = ItemCommercializationOptionBinding.inflate(inflater, parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CommercializationOption option = options.get(position);
        holder.bind(option, isSelected(position));
    }

    @Override
    public int getItemCount() {
        return options.size();
    }

    public Set<Integer> getSelectedPositions() {
        return selectedPositions;
    }

    public ArrayList<Integer> getSelectedItemsPositions() {
        return new ArrayList<>(selectedPositions);
    }

    public ArrayList<CommercializationOption> getSelectedItems() {
        ArrayList<CommercializationOption> selectedItems = new ArrayList<>();
        for (Integer position : selectedPositions) {
            if (position >= 0 && position < options.size()) {
                selectedItems.add(options.get(position));
            }
        }
        return selectedItems;
    }

    public boolean isSelected(int position) {
        return selectedPositions.contains(position);
    }

    // Add this method to toggle item selection
    public void toggleItemSelection(int position) {
        if (selectedPositions.contains(position)) {
            selectedPositions.remove(position);
        } else {
            selectedPositions.add(position);
        }
        notifyItemChanged(position);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemCommercializationOptionBinding binding;

        public ViewHolder(ItemCommercializationOptionBinding binding) {
            super(binding.getRoot());
            this.binding = binding;

            itemView.setOnClickListener(view -> {
                int position = getBindingAdapterPosition();
                if (position != RecyclerView.NO_POSITION) {
                    toggleItemSelection(position);
                }
            });
        }

        public void bind(final CommercializationOption option, boolean isSelected) {
            // Bind data to the layout using data binding
            binding.setOption(option);
            binding.executePendingBindings();

            // Set the background color based on selection
            int backgroundColor = isSelected ? Color.LTGRAY : Color.WHITE;
            binding.getRoot().setBackgroundColor(backgroundColor);
        }
    }
}
