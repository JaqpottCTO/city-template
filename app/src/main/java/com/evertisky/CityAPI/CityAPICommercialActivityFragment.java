package com.evertisky.CityAPI;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.evertisky.uamcitytemplatev2.R;

public class CityAPICommercialActivityFragment extends Fragment {
    private CityAPICommercialActivityAdapter adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cityapi_commercial_activity, container, false);

        // Setup the RecyclerView to display the commercial activities
        RecyclerView commercialActivitiesRecyclerView = view.findViewById(R.id.commercialActivitiesRecyclerView);
        commercialActivitiesRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new CityAPICommercialActivityAdapter();
        commercialActivitiesRecyclerView.setAdapter(adapter);

        // Load commercial activities - This method should fetch data and update the adapter
        loadCommercialActivities();

        return view;
    }

    private void loadCommercialActivities() {
        // Placeholder for loading commercial activities
        // Ideally, this method would fetch real data, for now, we'll simulate with dummy data
        adapter.submitList(CityAPIDummyData.getCityAPIDummyCommercialActivities());  // Implement getDummyCommercialActivities to return a list of commercial activity objects
    }
}
