package com.evertisky.CityAPI;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.evertisky.uamcitytemplatev2.R;

import java.util.ArrayList;
import java.util.List;

public class SectorUseCaseAdapter extends RecyclerView.Adapter<SectorUseCaseAdapter.ViewHolder> {
    private List<APISector> sectorUseCases = new ArrayList<>();

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the layout for this item
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.dash_sector_list_item, parent, false);
        // Return a new ViewHolder instance
        return new ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        // Bind data to your item views
    }

    @Override
    public int getItemCount() {
        return sectorUseCases.size();
    }

    public void updateData(List<APISector> newData) {
        sectorUseCases.clear();
        sectorUseCases.addAll(newData);
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        // Define your item views here

        public ViewHolder(View itemView) {
            super(itemView);
            // Initialize your item views
        }
    }
}
