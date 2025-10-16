package com.example.fragment_project.reset;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.fragment_project.R;
import com.example.fragment_project.viewModel.SharedViewModel;

public class ResetFragment extends Fragment {

    private SharedViewModel viewModel;
    private TextView tvCurrentValue;
    private Button btnReset;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_reset, container, false);

        viewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);

        tvCurrentValue = root.findViewById(R.id.tv_current_value);
        btnReset = root.findViewById(R.id.btn_reset);

        viewModel.getCounter().observe(getViewLifecycleOwner(), counter -> {
            tvCurrentValue.setText("Current: " + counter);
        });

        btnReset.setOnClickListener(v -> viewModel.reset());

        return root;
    }
}