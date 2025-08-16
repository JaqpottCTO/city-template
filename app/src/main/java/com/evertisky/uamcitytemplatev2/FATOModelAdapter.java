package com.evertisky.uamcitytemplatev2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class FATOModelAdapter extends RecyclerView.Adapter<FATOModelAdapter.ViewHolder> {

    private final ArrayList<FATOModel> fatoModels;
    private final OnItemClickListener clickListener;

    public FATOModelAdapter(ArrayList<FATOModel> fatoModels, OnItemClickListener listener) {
        this.fatoModels = fatoModels;
        this.clickListener = listener;
    }

    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_fato_model, parent, false);
        return new ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        FATOModel fatoModel = fatoModels.get(position);
        holder.bind(fatoModel);
        if (fatoModel.isSelected()) {
            holder.itemView.setBackgroundResource(R.drawable.selected_item_background);
        } else {
            holder.itemView.setBackgroundResource(R.drawable.normal_item_background);
        }
    }

    @Override
    public int getItemCount() {
        return fatoModels.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView titleTextView;
        private final TextView descriptionTextView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            titleTextView = itemView.findViewById(R.id.fatoTitleTextView);
            descriptionTextView = itemView.findViewById(R.id.fatoDescriptionTextView);

            itemView.setOnClickListener(v -> {
                if (clickListener != null) {
                    int position = getBindingAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        clickListener.onItemClick(position);
                    }
                }
            });
        }

        public void bind(final FATOModel fatoModel) {
            titleTextView.setText(fatoModel.getTitle());
            descriptionTextView.setText(fatoModel.getDescription());
        }
    }
}
