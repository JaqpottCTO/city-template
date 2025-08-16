package com.evertisky.uamcitytemplatev2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class OwnershipModelAdapter extends RecyclerView.Adapter<OwnershipModelAdapter.ViewHolder> {

    private final ArrayList<OwnershipModel> ownershipModels;
    private OnItemClickListener onItemClickListener;
    private int expandedPosition = RecyclerView.NO_POSITION;

    public OwnershipModelAdapter(ArrayList<OwnershipModel> ownershipModels) {
        this.ownershipModels = ownershipModels;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        onItemClickListener = listener;
    }

    public interface OnItemClickListener {
        void onItemClick(int position, View itemView);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_ownership_model, parent, false);
        return new ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        OwnershipModel ownershipModel = ownershipModels.get(position);
        holder.bind(ownershipModel, position); // Call the bind() method here
    }

    @Override
    public int getItemCount() {
        return (ownershipModels != null) ? ownershipModels.size() : 0;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView ownershipModelTitleTextView;
        private final TextView ownershipModelDescriptionTextView;
        private final TextView ownershipModelDetailDescriptionTextView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ownershipModelTitleTextView = itemView.findViewById(R.id.ownershipModelTitleTextView);
            ownershipModelDescriptionTextView = itemView.findViewById(R.id.ownershipModelDescriptionTextView);
            ownershipModelDetailDescriptionTextView = itemView.findViewById(R.id.ownershipModelDetailDescriptionTextView);

            itemView.setOnClickListener(v -> {
                int position = getBindingAdapterPosition();
                if (position != RecyclerView.NO_POSITION) {
                    if (position == expandedPosition) {
                        expandedPosition = RecyclerView.NO_POSITION;
                        notifyItemChanged(position);
                    } else {
                        if (onItemClickListener != null) {
                            onItemClickListener.onItemClick(position, itemView);
                        }
                    }
                }
            });
        }

        public void bind(final OwnershipModel ownershipModel, int position) {
            ownershipModelTitleTextView.setText(ownershipModel.getTitle());
            ownershipModelDescriptionTextView.setText(ownershipModel.getDescription());
            ownershipModelDetailDescriptionTextView.setText(ownershipModel.getDetailDescription());
            boolean isExpanded = position == expandedPosition;
            ownershipModelDetailDescriptionTextView.setVisibility(isExpanded ? View.VISIBLE : View.GONE);
        }
    }
}
