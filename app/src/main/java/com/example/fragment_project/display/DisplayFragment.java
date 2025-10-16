package com.example.fragment_project.display;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.example.fragment_project.R;
import com.example.fragment_project.viewModel.SharedViewModel;

public class DisplayFragment extends Fragment {

    private SharedViewModel viewModel;
    private TextView tvDisplay, tvStatus;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_display, container, false);

        viewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);

        tvDisplay = root.findViewById(R.id.tv_display);
        tvStatus = root.findViewById(R.id.tv_status);

        viewModel.getCounter().observe(getViewLifecycleOwner(), counter -> {
            tvDisplay.setText("Current Value: " + counter);

            if (counter > 0) {
                tvStatus.setText("Positive ✓");
                tvStatus.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
            } else if (counter < 0) {
                tvStatus.setText("Negative ✗");
                tvStatus.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            } else {
                tvStatus.setText("Zero");
                tvStatus.setTextColor(getResources().getColor(android.R.color.darker_gray));
            }
        });

        return root;
    }
}