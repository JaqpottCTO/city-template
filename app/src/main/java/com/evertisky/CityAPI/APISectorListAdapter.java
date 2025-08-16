package com.evertisky.CityAPI;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.evertisky.uamcitytemplatev2.R;

import java.util.ArrayList;
import java.util.List;

public class APISectorListAdapter extends RecyclerView.Adapter<APISectorListAdapter.SectorViewHolder> {
    private final List<APISector> sectors;
    private final LayoutInflater mInflater;
    private final SectorItemClickListener mClickListener;

    public APISectorListAdapter(Context context, List<APISector> sectors, SectorItemClickListener clickListener) {
        this.mInflater = LayoutInflater.from(context);
        this.sectors = sectors;
        this.mClickListener = clickListener;
    }

    public void updateData(List<APISector> newSectors) {
        DiffUtil.DiffResult diffResult = DiffUtil.calculateDiff(new SectorDiffCallback(this.sectors, newSectors));
        this.sectors.clear();
        this.sectors.addAll(newSectors);
        diffResult.dispatchUpdatesTo(this);
    }

    @NonNull
    @Override
    public SectorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = mInflater.inflate(R.layout.dash_sector_list_item, parent, false);
        return new SectorViewHolder(itemView, mClickListener);
    }


    @Override
    public void onBindViewHolder(@NonNull SectorViewHolder holder, int position) {
        APISector sector = sectors.get(position);
        holder.sectorName.setText(sector.getName());
        holder.activityLevel.setText(sector.getActivityLevel());
        holder.bind(sector); // This line calls the bind() method
    }


    @Override
    public int getItemCount() {
        return sectors.size();
    }

    class SectorViewHolder extends RecyclerView.ViewHolder {
        final TextView sectorName;
        final TextView activityLevel;
        private final SectorItemClickListener clickListener;

        SectorViewHolder(View itemView, SectorItemClickListener listener) {
            super(itemView);
            sectorName = itemView.findViewById(R.id.sectorName);
            activityLevel = itemView.findViewById(R.id.activityLevel);
            this.clickListener = listener;
            itemView.setOnClickListener(v -> clickListener.onSectorItemClick(sectors.get(getAdapterPosition())));
        }

        void bind(APISector sector) {
            sectorName.setText(sector.getName());
            activityLevel.setText(sector.getActivityLevel());
            itemView.setTag(sector);
            setActivityHeatBarColor(sector);
        }

        private void setActivityHeatBarColor(APISector sector) {
            Context context = itemView.getContext();
            String activityLevelNormalized = sector.getActivityLevel().trim().toLowerCase();
            View activityHeatBar = itemView.findViewById(R.id.activityHeatBar);
            Log.d("SectorListAdapter", "Processing activity level: " + activityLevelNormalized); // Debugging log

            switch (activityLevelNormalized) {
                case "high":
                    activityLevel.setBackgroundColor(ContextCompat.getColor(context, R.color.heatColorHigh));
                    Log.d("SectorListAdapter", "Set color to High"); // Debugging log
                    break;
                case "medium":
                    activityLevel.setBackgroundColor(ContextCompat.getColor(context, R.color.heatColorMedium));
                    Log.d("SectorListAdapter", "Set color to Medium"); // Debugging log
                    break;
                case "low":
                    activityLevel.setBackgroundColor(ContextCompat.getColor(context, R.color.heatColorLow));
                    Log.d("SectorListAdapter", "Set color to Low"); // Debugging log
                    break;
                default:
                    Log.d("SectorListAdapter", "Default case hit, check activity level values"); // Debugging log
                    break;
            }
        }
    }
    public interface SectorItemClickListener {
        void onSectorItemClick(APISector sector);
    }

    static class SectorDiffCallback extends DiffUtil.Callback {
        List<APISector> oldList;
        List<APISector> newList;

        SectorDiffCallback(List<APISector> oldList, List<APISector> newList) {
            this.oldList = new ArrayList<>(oldList);
            this.newList = new ArrayList<>(newList);
        }

        @Override
        public int getOldListSize() {
            return oldList.size();
        }

        @Override
        public int getNewListSize() {
            return newList.size();
        }

        @Override
        public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
            // Assume Sector has a proper equals method for content comparison
            return oldList.get(oldItemPosition).getId().equals(newList.get(newItemPosition).getId());
        }

        @Override
        public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
            return oldList.get(oldItemPosition).equals(newList.get(newItemPosition));
        }
    }
}
