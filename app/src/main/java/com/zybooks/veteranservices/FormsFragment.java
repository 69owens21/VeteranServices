package com.zybooks.veteranservices;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

public class FormsFragment extends Fragment {

    // URLs for the forms
    private static final String FORM_1_URL = "https://it-lf-ecmf2.it.tamu.edu/Forms/VCRT";
    private static final String FORM_2_URL = "https://www.example.com/checklist"; // Check this URL!
    private static final String FORM_3_URL = "https://www.example.com/hazlewood";  // Check this URL!
    private static final String FORM_4_URL = "https://it-lf-ecmf2.it.tamu.edu/Forms/VSTATE";
    private static final String FORM_5_URL = "https://it-lf-ecmf2.it.tamu.edu/Forms/HZAPPI";
    private static final String FORM_6_URL = "https://it-lf-ecmf2.it.tamu.edu/Forms/HZAPPC";
    private static final String FORM_7_URL = "https://tamut.edu/enrollment-services/veterans-services/files/legacy-revocation-form.pdf";
    private static final String FORM_8_URL = "https://tamut.edu/enrollment-services/veterans-services/files/vaform-22-869-application-for-work-study-allowance.pdf";
    private static final String FORM_9_URL = "https://it-lf-ecmf2.it.tamu.edu/Forms/MISCELIG";
    private static final String FORM_10_URL = "https://it-lf-ecmf2.it.tamu.edu/Forms/EduBeneElig";

    private static final String[] FORM_URLS = {
            FORM_1_URL, FORM_2_URL, FORM_3_URL, FORM_4_URL, FORM_5_URL,
            FORM_6_URL, FORM_7_URL, FORM_8_URL, FORM_9_URL, FORM_10_URL
    };

    public FormsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_forms, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Log.d("FormsFragment", "onViewCreated called");

        // Map button IDs to their corresponding URLs
        int[] buttonIds = {
                R.id.button1, R.id.button2, R.id.button3, R.id.button4, R.id.button5,
                R.id.button6, R.id.button7, R.id.button8, R.id.button9, R.id.button10
        };

        // Loop through the button IDs and URLs to set the click listeners
        for (int i = 0; i < buttonIds.length; i++) {
            Button button = view.findViewById(buttonIds[i]);
            final String url = FORM_URLS[i];

            if (button != null) {
                Log.d("FormsFragment", "Button " + (i+1) + " found, setting listener");
                button.setOnClickListener(v -> openLink(url));
            } else {
                Log.e("FormsFragment", "Button " + (i+1) + " is NULL!");
            }
        }
    }

    private void openLink(String url) {
        Log.d("FormsFragment", "openLink called with URL: " + url);

        try {
            Uri webpage = Uri.parse(url);
            Intent intent = new Intent(Intent.ACTION_VIEW, webpage);
            startActivity(intent);
            Log.d("FormsFragment", "Intent started successfully");
        } catch (Exception e) {
            Log.e("FormsFragment", "Error opening link: " + e.getMessage());
            Toast.makeText(getContext(), "Error opening link: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}