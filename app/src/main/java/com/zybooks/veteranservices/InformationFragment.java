package com.zybooks.veteranservices;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.lifecycle.ViewModelProvider;

import com.zybooks.veteranservices.model.InfoDesc; // Use the correct model
// REMOVED: import com.zybooks.veteranservices.model.VetInfo;
import com.zybooks.veteranservices.viewmodel.InfoAdapter; // Use the correct adapter
import com.zybooks.veteranservices.viewmodel.InfoListViewModel; // Use the correct ViewModel
// REMOVED: import com.zybooks.veteranservices.viewmodel.VetAdapter;
// REMOVED: import com.zybooks.veteranservices.viewmodel.VetListViewModel;

import java.util.List;

public class InformationFragment extends Fragment {

    private InfoAdapter infoAdapter;
    private InfoListViewModel infoListViewModel;

    // Renamed for clarity, though the value can remain the same if used by other code
    public static final String EXTRA_INFO_ID = "com.zybooks.veteranserivces.vet_id";

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        // Inflate the layout
        return inflater.inflate(R.layout.fragment_information, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // --- 1. Initialize ViewModel and RecyclerView ---
        // FIX: Use InfoListViewModel.class
        infoListViewModel = new ViewModelProvider(this).get(InfoListViewModel.class);

        // Assuming R.id.info_list_recycler_view is correct in your layout
        RecyclerView infoRecyclerView = view.findViewById(R.id.info_list_recycler_view);
        infoRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Initialize the Adapter and set it to the RecyclerView
        // FIX: Pass the click handler (onInfoClick must accept InfoDesc)
        infoAdapter = new InfoAdapter(this::onInfoClick);
        infoRecyclerView.setAdapter(infoAdapter);

        // --- 2. Populate RecyclerView Data ---
        // FIX: Call the correct method on the correct ViewModel (infoListViewModel)
        List<InfoDesc> infoDescs = infoListViewModel.getInfo();

        // FIX: Use infoAdapter and the correct set method (setInfoDescs)
        infoAdapter.setInfoDescs(infoDescs);
    } // <-- Added missing closing brace

    /**
     * Click handler method passed to the InfoAdapter.
     * Launches the InfoDetailActivity when a card is clicked.
     */
    private void onInfoClick(InfoDesc infoDesc) { // FIX: Parameter must be InfoDesc to match InfoAdapter
        // FIX: Launch the corrected activity
        Intent intent = new Intent(getContext(), InfoDetailActivity.class);

        // FIX: Use the corrected constant EXTRA_INFO_ID and the infoDesc variable
        intent.putExtra(EXTRA_INFO_ID, infoDesc.getId());
        startActivity(intent);
    }
}