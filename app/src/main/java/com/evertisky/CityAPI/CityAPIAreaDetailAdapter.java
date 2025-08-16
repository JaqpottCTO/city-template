package com.evertisky.CityAPI;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Objects;

public class CityAPIAreaDetailAdapter extends ListAdapter<CityAPIAreaDetail, CityAPIAreaDetailAdapter.AreaDetailViewHolder> {

    protected CityAPIAreaDetailAdapter() {
        super(new DiffUtil.ItemCallback<CityAPIAreaDetail>() {
            @Override
            public boolean areItemsTheSame(@NonNull CityAPIAreaDetail oldItem, @NonNull CityAPIAreaDetail newItem) {
                return oldItem.getId().equals(newItem.getId()); // Corrected to use .equals() for string comparison
            }

            @Override
            public boolean areContentsTheSame(@NonNull CityAPIAreaDetail oldItem, @NonNull CityAPIAreaDetail newItem) {
                return Objects.equals(oldItem, newItem); // Ensure CityAPIAreaDetail properly overrides equals() if necessary
            }
        });
    }


    @NonNull
    @Override
    public AreaDetailViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(android.R.layout.simple_list_item_1, parent, false);
        return new AreaDetailViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AreaDetailViewHolder holder, int position) {
        CityAPIAreaDetail detail = getItem(position);
        holder.textView.setText(detail.getFormattedDetails()); // Use the new method here
    }

    static class AreaDetailViewHolder extends RecyclerView.ViewHolder {
        TextView textView;

        public AreaDetailViewHolder(@NonNull View itemView) {
            super(itemView);
            textView = itemView.findViewById(android.R.id.text1);
        }
    }
}
