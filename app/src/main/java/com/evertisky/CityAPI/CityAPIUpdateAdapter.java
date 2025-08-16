package com.evertisky.CityAPI;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

public class CityAPIUpdateAdapter extends ListAdapter<CityAPIUpdate, CityAPIUpdateAdapter.UpdateViewHolder> {
    public CityAPIUpdateAdapter() {
        super(new DiffUtil.ItemCallback<CityAPIUpdate>() {
            @Override
            public boolean areItemsTheSame(@NonNull CityAPIUpdate oldItem, @NonNull CityAPIUpdate newItem) {
                return oldItem.getId().equals(newItem.getId());
            }

            @Override
            public boolean areContentsTheSame(@NonNull CityAPIUpdate oldItem, @NonNull CityAPIUpdate newItem) {
                return oldItem.equals(newItem);
            }
        });
    }

    @NonNull
    @Override
    public UpdateViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(android.R.layout.simple_list_item_1, parent, false);
        return new UpdateViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UpdateViewHolder holder, int position) {
        CityAPIUpdate update = getItem(position);
        holder.textView.setText(update.getMessage());
    }

    static class UpdateViewHolder extends RecyclerView.ViewHolder {
        TextView textView;

        UpdateViewHolder(@NonNull View itemView) {
            super(itemView);
            textView = itemView.findViewById(android.R.id.text1);
        }
    }
}
