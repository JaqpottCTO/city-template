package com.evertisky.uamcitytemplatev2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class VertiportAdapter extends RecyclerView.Adapter<VertiportAdapter.ViewHolder> {

    private final ArrayList<VertiportModel> vertiportModels;
    private OnItemClickListener clickListener;

    public VertiportAdapter(ArrayList<VertiportModel> vertiportModels, VertiportModelingActivity vertiportModelingActivity) {
        this.vertiportModels = vertiportModels;
    }

    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.clickListener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_vertiport, parent, false);
        return new ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        VertiportModel vertiportModel = vertiportModels.get(position);
        holder.bind(vertiportModel);

        // Check if the item is selected and update the UI accordingly
        holder.itemView.setBackgroundResource(!vertiportModel.isSelected() ? R.drawable.normal_item_background : R.drawable.selected_item_background);
    }

    @Override
    public int getItemCount() {
        return vertiportModels.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView titleTextView;
        private final TextView descriptionTextView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            titleTextView = itemView.findViewById(R.id.titleTextView);
            descriptionTextView = itemView.findViewById(R.id.resultDescriptionTextView);

            itemView.setOnClickListener(v -> {
                if (clickListener != null) {
                    int position = getBindingAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        clickListener.onItemClick(position);
                    }
                }
            });
        }

        public void bind(final VertiportModel vertiportModel) {
            int bindingAdapterPosition = getBindingAdapterPosition();
            if (bindingAdapterPosition != RecyclerView.NO_POSITION) {
                // Check the getBindingAdapterPosition() method and make sure that it is not RecyclerView.NO_POSITION
                if (titleTextView != null && descriptionTextView != null) {
                    titleTextView.setText(vertiportModel.getModelName());
                    descriptionTextView.setText(vertiportModel.getDescription());
                }
            }
        }
    }
}