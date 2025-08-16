package com.evertisky.CityAPI;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

public class CityAPITrafficSummaryAdapter extends ListAdapter<CityAPITrafficSummary, CityAPITrafficSummaryAdapter.CityAPITrafficSummaryViewHolder> {

    public CityAPITrafficSummaryAdapter() {
        super(new DiffUtil.ItemCallback<CityAPITrafficSummary>() {
            @Override
            public boolean areItemsTheSame(@NonNull CityAPITrafficSummary oldItem, @NonNull CityAPITrafficSummary newItem) {
                return oldItem.getId().equals(newItem.getId());
            }

            @Override
            public boolean areContentsTheSame(@NonNull CityAPITrafficSummary oldItem, @NonNull CityAPITrafficSummary newItem) {
                return oldItem.equals(newItem);
            }
        });
    }

    @NonNull
    @Override
    public CityAPITrafficSummaryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(android.R.layout.simple_list_item_1, parent, false);
        return new CityAPITrafficSummaryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CityAPITrafficSummaryViewHolder holder, int position) {
        CityAPITrafficSummary summary = getItem(position);
        holder.textView.setText(summary.getTrafficDetails());
    }

    static class CityAPITrafficSummaryViewHolder extends RecyclerView.ViewHolder {
        TextView textView;

        public CityAPITrafficSummaryViewHolder(@NonNull View itemView) {
            super(itemView);
            textView = itemView.findViewById(android.R.id.text1);
        }
    }
}

