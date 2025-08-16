package com.evertisky.CityAPI;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

public class CityAPIPublicSafetyRoutesAdapter extends ListAdapter<CityAPIPublicSafetyRoute, CityAPIPublicSafetyRoutesAdapter.CityAPIPublicSafetyRouteViewHolder> {

    public CityAPIPublicSafetyRoutesAdapter() {
        super(new DiffUtil.ItemCallback<CityAPIPublicSafetyRoute>() {
            @Override
            public boolean areItemsTheSame(@NonNull CityAPIPublicSafetyRoute oldItem, @NonNull CityAPIPublicSafetyRoute newItem) {
                return oldItem.getId().equals(newItem.getId());
            }

            @Override
            public boolean areContentsTheSame(@NonNull CityAPIPublicSafetyRoute oldItem, @NonNull CityAPIPublicSafetyRoute newItem) {
                return oldItem.equals(newItem);
            }
        });
    }

    @NonNull
    @Override
    public CityAPIPublicSafetyRouteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(android.R.layout.simple_list_item_1, parent, false);
        return new CityAPIPublicSafetyRouteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CityAPIPublicSafetyRouteViewHolder holder, int position) {
        CityAPIPublicSafetyRoute route = getItem(position);
        holder.textView.setText(route.getDescription());
    }

    static class CityAPIPublicSafetyRouteViewHolder extends RecyclerView.ViewHolder {
        TextView textView;

        public CityAPIPublicSafetyRouteViewHolder(@NonNull View itemView) {
            super(itemView);
            textView = itemView.findViewById(android.R.id.text1);
        }
    }
}
