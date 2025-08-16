package com.evertisky.CityAPI;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.evertisky.uamcitytemplatev2.R;


public class CityAPIHeaderFragment extends Fragment {
    private CityAPIHeaderConfig headerConfig;

    public static CityAPIHeaderFragment newInstance(CityAPIHeaderConfig headerConfig) {
        CityAPIHeaderFragment fragment = new CityAPIHeaderFragment();
        Bundle args = new Bundle();
        args.putParcelable("headerConfig", headerConfig);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            headerConfig = getArguments().getParcelable("headerConfig");
            if (headerConfig == null) {
                // Handle the case where headerConfig is unexpectedly null
            }
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cityapi_header, container, false);
        TextView cityName = view.findViewById(R.id.textCityName);
        TextView sectorName = view.findViewById(R.id.textSectorName);
        TextView vertiportName = view.findViewById(R.id.textVertiportName);

        if (headerConfig != null) {
            cityName.setText(headerConfig.getCityName());
            sectorName.setText(headerConfig.getSectorName());
            vertiportName.setText(headerConfig.getVertiportName());
        }

        return view;
    }
}
