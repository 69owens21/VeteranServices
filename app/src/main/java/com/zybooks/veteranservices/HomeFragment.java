package com.zybooks.veteranservices;


import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager; // Import for LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView; // Import for RecyclerView
import androidx.lifecycle.ViewModelProvider; // Import for ViewModelProvider


import com.zybooks.veteranservices.R;

import java.util.List;

public class HomeFragment extends Fragment {

    private TextView welcomeTextView;


    // Constant for passing Advisor ID to the detail screen
    public static final String EXTRA_ADVISOR_ID = "com.zybooks.tamutapp.advisor_id";

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        // Inflate the layout (now containing the RecyclerView)
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // --- 1. Initialize ViewModel and RecyclerView ---

        // Initialize the ViewModel


    }
}