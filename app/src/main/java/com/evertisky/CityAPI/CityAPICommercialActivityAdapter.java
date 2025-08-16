package com.evertisky.CityAPI;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

public class CityAPICommercialActivityAdapter extends ListAdapter<CityAPICommercialActivity, CityAPICommercialActivityAdapter.CityAPICommercialActivityViewHolder> {

    public CityAPICommercialActivityAdapter() {
        super(new DiffUtil.ItemCallback<>() {
            @Override
            public boolean areItemsTheSame(@NonNull CityAPICommercialActivity oldItem, @NonNull CityAPICommercialActivity newItem) {
                return oldItem.getId().equals(newItem.getId());
            }

            @Override
            public boolean areContentsTheSame(@NonNull CityAPICommercialActivity oldItem, @NonNull CityAPICommercialActivity newItem) {
                return oldItem.equals(newItem);
            }
        });
    }

    @NonNull
    @Override
    public CityAPICommercialActivityViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(android.R.layout.simple_list_item_1, parent, false);
        return new CityAPICommercialActivityViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CityAPICommercialActivityViewHolder holder, int position) {
        CityAPICommercialActivity activity = getItem(position);
        holder.textView.setText(activity.getDescription());
    }

    static class CityAPICommercialActivityViewHolder extends RecyclerView.ViewHolder {
        TextView textView;

        public CityAPICommercialActivityViewHolder(@NonNull View itemView) {
            super(itemView);
            textView = itemView.findViewById(android.R.id.text1);
        }
    }
}
