// FundingModelAdapter.java
package com.evertisky.uamcitytemplatev2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class FundingModelAdapter extends RecyclerView.Adapter<FundingModelAdapter.ViewHolder> {

    private final ArrayList<FundingModel> fundingModels;
    private OnItemClickListener onItemClickListener;
    private int selectedPosition = RecyclerView.NO_POSITION;

    public FundingModelAdapter(ArrayList<FundingModel> fundingModels) {
        this.fundingModels = fundingModels;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        onItemClickListener = listener;
    }

    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_funding_model, parent, false);
        return new ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        FundingModel fundingModel = fundingModels.get(position);
        holder.bind(fundingModel, position);
    }

    @Override
    public int getItemCount() {
        return fundingModels.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView fundingModelTitleTextView;
        private final TextView fundingModelDescriptionTextView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            fundingModelTitleTextView = itemView.findViewById(R.id.fundingModelTitleTextView);
            fundingModelDescriptionTextView = itemView.findViewById(R.id.fundingModelDescriptionTextView);

            itemView.setOnClickListener(v -> {
                int position = getAbsoluteAdapterPosition();
                if (position != RecyclerView.NO_POSITION) {
                    if (position == selectedPosition) {
                        selectedPosition = RecyclerView.NO_POSITION;
                    } else {
                        selectedPosition = position;
                    }
                    notifyDataSetChanged();
                    onItemClickListener.onItemClick(position);
                }
            });
        }

        public void bind(final FundingModel fundingModel, int position) {
            fundingModelTitleTextView.setText(fundingModel.getTitle());
            fundingModelDescriptionTextView.setText(fundingModel.getBriefDescription());

            boolean isSelected = position == selectedPosition;
            itemView.setSelected(isSelected);
        }
    }
}
