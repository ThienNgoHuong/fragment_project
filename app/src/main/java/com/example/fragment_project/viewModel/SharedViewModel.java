package com.example.fragment_project.viewModel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class SharedViewModel extends ViewModel {
    private final MutableLiveData<Integer> counter = new MutableLiveData<>(0);

    public MutableLiveData<Integer> getCounter() {
        return counter;
    }

    public void increment() {
        Integer value = counter.getValue();
        if (value != null) {
            counter.setValue(value + 1);
        }
    }

    public void decrement() {
        Integer value = counter.getValue();
        if (value != null) {
            counter.setValue(value - 1);
        }
    }

    public void reset() {
        counter.setValue(0);
    }
}