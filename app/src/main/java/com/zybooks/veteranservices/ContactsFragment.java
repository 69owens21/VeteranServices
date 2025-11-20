package com.zybooks.veteranservices;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.zybooks.veteranservices.model.VetInfo;
import com.zybooks.veteranservices.viewmodel.VetAdapter;
import com.zybooks.veteranservices.viewmodel.VetListViewModel;

import java.util.List;

public class ContactsFragment extends Fragment {


    public static final String EXTRA_VET_ID =
            "com.zybooks.veteranservices.vet_id";

    private VetAdapter vetAdapter;
    private VetListViewModel vetListViewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        return inflater.inflate(R.layout.fragment_contacts, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // ViewModel
        vetListViewModel = new ViewModelProvider(this)
                .get(VetListViewModel.class);

        // RecyclerView setup
        RecyclerView vetRecyclerView = view.findViewById(R.id.vet_list_recycler_view);
        vetRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        vetAdapter = new VetAdapter(this::onVetClick);
        vetRecyclerView.setAdapter(vetAdapter);

        // Observe LiveData from ViewModel
        vetListViewModel.getVetsLiveData().observe(
                getViewLifecycleOwner(),
                new Observer<List<VetInfo>>() {
                    @Override
                    public void onChanged(List<VetInfo> vets) {
                        vetAdapter.setVets(vets);
                    }
                }
        );
    }

    // CLICK HANDLER
    private void onVetClick(VetInfo vetInfo) {
        Intent intent = new Intent(getContext(), VetDetailActivity.class);


        intent.putExtra(EXTRA_VET_ID, vetInfo.getId());

        startActivity(intent);
    }
}
