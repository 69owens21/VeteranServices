package com.zybooks.veteranservices.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData; // <-- NEW IMPORT

import com.zybooks.veteranservices.model.VetInfo;
import com.zybooks.veteranservices.repo.VetRepository;

import java.util.List;

public class VetListViewModel extends AndroidViewModel {

    private final VetRepository vetRepo;

    // Constructor required for a ViewModel
    public VetListViewModel(Application application) {
        super(application);
        // Get the singleton instance of the repository
        vetRepo = VetRepository.getInstance(application.getApplicationContext());
    }

    /**
     * Returns a LiveData object containing the list of all VetInfo objects.
     * The LiveData allows the Fragment to observe data changes.
     */
    public LiveData<List<VetInfo>> getVetsLiveData() { // <-- CHANGED METHOD
        // Assuming VetRepository now provides a LiveData method
        return vetRepo.getVetsLiveData();
    }

    // NOTE: The old 'getVets()' method should be removed to avoid confusion.
    // If you need it for legacy reasons, ensure it calls the repository's LiveData source.

    public void addVet(VetInfo vetInfo) {
        vetRepo.addVet(vetInfo);
    }
}