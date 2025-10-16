package com.example.fragment_project.counter;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.example.fragment_project.R;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.fragment_project.viewModel.SharedViewModel;

public class CounterFragment extends Fragment {

    private SharedViewModel viewModel;
    private TextView tvCounter;
    private Button btnIncrement, btnDecrement;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_counter, container, false);

        viewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);

        tvCounter = root.findViewById(R.id.tv_counter);
        btnIncrement = root.findViewById(R.id.btn_increment);
        btnDecrement = root.findViewById(R.id.btn_decrement);

        viewModel.getCounter().observe(getViewLifecycleOwner(), counter -> {
            tvCounter.setText(String.valueOf(counter));
        });

        btnIncrement.setOnClickListener(v -> viewModel.increment());
        btnDecrement.setOnClickListener(v -> viewModel.decrement());

        return root;
    }
}