package com.zybooks.veteranservices.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;

import com.zybooks.veteranservices.model.InfoDesc; // Now using InfoDesc
import com.zybooks.veteranservices.repo.InfoRepository; // Now using InfoRepository

import java.util.List;

public class InfoListViewModel extends AndroidViewModel {

    private final InfoRepository infoRepo; // Correct repository variable

    // FIX 1: Constructor name must match the class name
    public InfoListViewModel(Application application) {
        super(application);
        // Get the singleton instance of the repository
        infoRepo = InfoRepository.getInstance(application.getApplicationContext());
    }

    /**
     * Returns the list of all info descriptions from the repository.
     */
    public List<InfoDesc> getInfo() {
        // FIX 2: Call the correct method from InfoRepository
        return infoRepo.getInfoDescriptions();
    }

    /**
     * Placeholder for adding a new info description.
     */
    // FIX 3: Use InfoDesc model and the correct repository variable (infoRepo)
    public void addInfo(InfoDesc infoDesc) {
        infoRepo.addInfo(infoDesc);
    }
}