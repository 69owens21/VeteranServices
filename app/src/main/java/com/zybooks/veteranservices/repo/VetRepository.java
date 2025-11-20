package com.zybooks.veteranservices.repo;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.zybooks.veteranservices.model.VetInfo;
import com.zybooks.veteranservices.model.VetSubject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class VetRepository {

    private static VetRepository mVetRepo;
    private final List<VetSubject> mSubjectList;
    private final HashMap<Long, List<VetInfo>> mVetMap;

    // NEW: MutableLiveData to hold the combined list of all VetInfo objects
    private final MutableLiveData<List<VetInfo>> mAllVetsLiveData;

    // Singleton
    public static VetRepository getInstance(Context context) {
        if (mVetRepo == null) {
            mVetRepo = new VetRepository(context);
        }
        return mVetRepo;
    }

    private VetRepository(Context context) {
        mSubjectList = new ArrayList<>();
        mVetMap = new HashMap<>();
        // INITIALIZE LiveData
        mAllVetsLiveData = new MutableLiveData<>();
        addStarterData();
        // Post the initial data right after it's loaded
        updateAllVetsLiveData();
    }

    // Create a VetInfo object
    private VetInfo createVet(long id, String name, String info,
                              String email, String phone, long subjectId) {

        VetInfo vetInfo = new VetInfo();

        vetInfo.setId(id);
        vetInfo.setText(name);
        vetInfo.setAnswer(info);
        vetInfo.setEmail(email);
        vetInfo.setPhone(phone);
        vetInfo.setSubjectId(subjectId);

        return vetInfo;
    }

    // Add subject + create its mapping list
    private void addVetSubject(VetSubject subject) {
        mSubjectList.add(subject);
        mVetMap.put(subject.getId(), new ArrayList<>());
    }

    // Add Vet to map
    public void addVet(VetInfo vetInfo) {
        List<VetInfo> vetList = mVetMap.get(vetInfo.getSubjectId());
        if (vetList != null) {
            vetList.add(vetInfo);
            // NEW: Update LiveData after adding new data
            updateAllVetsLiveData();
        }
    }

    // NEW HELPER: Collects all vets and updates the LiveData
    private void updateAllVetsLiveData() {
        List<VetInfo> allVets = new ArrayList<>();
        for (List<VetInfo> vetList : mVetMap.values()) {
            allVets.addAll(vetList);
        }
        // Use postValue() if on a background thread, setValue() if on the main thread
        mAllVetsLiveData.setValue(allVets);
    }

    // REPLACED getVets(): Returns the observable LiveData object
    public LiveData<List<VetInfo>> getVetsLiveData() {
        return mAllVetsLiveData;
    }

    // Get one vet (Used by VetDetailActivity)
    public VetInfo getVet(long vetId) {
        for (List<VetInfo> vetList : mVetMap.values()) {
            for (VetInfo vetInfo : vetList) {
                if (vetInfo.getId() == vetId) {
                    return vetInfo;
                }
            }
        }
        return null;
    }

    // Subjects list
    public List<VetSubject> getSubjects() {
        return mSubjectList;
    }

    // Return a single subject
    public VetSubject getSubject(long subjectId) {
        for (VetSubject subject : mSubjectList) {
            if (subject.getId() == subjectId) {
                return subject;
            }
        }
        return null;
    }

    // Populate starter data
    private void addStarterData() {
        long nextId = 1;
        //CONTACTS INFORMATION

        // 5. Staff Contacts
        VetSubject StaffInfo = new VetSubject("Staff Contacts");
        StaffInfo.setId(nextId++);
        addVetSubject(StaffInfo);

        VetInfo michael = createVet(nextId++, "Michael Fuller",
                "Director of Financial Aid and Veteran Services",
                "mfuller@tamut.edu", "9032233060", StaffInfo.getId());
        addVet(michael);

        VetInfo robert = createVet(nextId++, "Robert Hernandez",
                "Manager of Veterans Service Center",
                "rhernandez@tamut.edu", "9032233167", StaffInfo.getId());
        addVet(robert);

        VetInfo david = createVet(nextId++, "David Rodeheaver",
                "Veterans Services Admission Coordinator",
                "drodeheaver@tamut.edu", "9032233169", StaffInfo.getId());
        addVet(david);

        // 6. General Contact
        VetSubject contact = new VetSubject("General Contact");
        contact.setId(nextId++);
        addVetSubject(contact);

        VetInfo contactInfo = createVet(nextId++, "Veterans Office Contact",
                "Contact the Veterans Office directly for general inquiries, scheduling, or documentation submission.",
                "veterans@tamut.edu", "9033346602", contact.getId());
        addVet(contactInfo);

        VetSubject MainInfo = new VetSubject("MainInfo");
        MainInfo.setId(nextId++);
        addVetSubject(MainInfo);

        VetInfo MyVa = createVet(nextId++, "MyVA 411 Main Hotline",
                "As a Veteran, family member, caregiver, and survivor, you can contact us using this main, toll-free number. You’ll choose from the recorded menu to connect to a specific department or office. ",
                "", "8006982411", contact.getId());
        addVet(MyVa);

        VetInfo BenHot = createVet(nextId++, "VA Benefits Hotline",
                "Call the VA benefits hotline to get help with these needs:\n" +
                        "\n" +
                        "Find out the status of a claim or appeal for disability compensation, pension, or survivors benefits (including a PACT Act claim)\n" +
                        "Update your direct deposit information, address, or dependent information\n" +
                        "Request a letter\n" +
                        "Report the death of a Veteran or beneficiary\n" +
                        "Get answers to your other questions about VA benefits",
                "", "8008271000", contact.getId());
        addVet(BenHot);

        VetInfo MyHealth = createVet(nextId++, "VA Health Benefits Hotline",
                "As a Veteran, family member, caregiver, and survivor, you can contact us using this main, toll-free number. You’ll choose from the recorded menu to connect to a specific department or office. ",
                "", "8772228387", contact.getId());
        addVet(MyHealth);

        VetInfo MyGi = createVet(nextId++, "GI Bill Hotline",
                "Call the GI Bill hotline to get help with these needs:\n" +
                        "\n" +
                        "Find out how to verify your enrollment\n" +
                        "Update your direct deposit information or address\n" +
                        "Check your most recent payment information using our automated system\n" +
                        "Get answers to your other questions about VA education benefits and claims",
                "", "8884424551", contact.getId());
        addVet(MyGi);

        VetInfo Homeless = createVet(nextId++, "National Call Center for Homeless Veterans",
                "Call the National Call Center for Homeless Veterans to talk privately with a trained VA representative for free. We offer many programs and services that may help. We can also connect you with resources in your community. Our team is here to provide support and guidance, and we’ll work with you to explore the available options. ",
                "", "8774243838", contact.getId());
        addVet(Homeless);

        VetInfo HealthE = createVet(nextId++, "My HealtheVet Help Desk",
                "Call our help desk for technical support for managing your health care online with My HealtheVet. You can get help accessing My HealtheVet tools, managing appointments, sending messages to your care team, and more. ",
                "", "8773270022", contact.getId());
        addVet(HealthE);

    }
}