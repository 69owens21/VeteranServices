package com.zybooks.veteranservices;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.os.Bundle;
import android.widget.TextView;

import com.zybooks.veteranservices.model.VetInfo;
import com.zybooks.veteranservices.repo.VetRepository;

public class VetDetailActivity extends AppCompatActivity {

    public static final String EXTRA_VET_ID = "com.zybooks.veteranservices.vet_id";

    private VetRepository mVetRepository;

    private TextView mNameTextView;
    private TextView mMajorTextView;
    private TextView mEmailTextView;
    private TextView mPhoneTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vet_detail);

        // Set up the Toolbar as the ActionBar
        Toolbar toolbar = findViewById(R.id.advisor_detail_toolbar);
        setSupportActionBar(toolbar);

        // Enable back button in action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        mVetRepository = VetRepository.getInstance(this);

        // MATCHES your XML IDs now
        mNameTextView = findViewById(R.id.vet_title_text_view);
        mMajorTextView = findViewById(R.id.vet_detail_text_view);
        mEmailTextView = findViewById(R.id.email_text_view);
        mPhoneTextView = findViewById(R.id.phone_text_view);

        long vetId = getIntent().getLongExtra(EXTRA_VET_ID, -1);

        if (vetId != -1) {
            VetInfo vet = mVetRepository.getVet(vetId);
            if (vet != null) {
                bindVetInfo(vet);
            }
        }
    }

    private void bindVetInfo(VetInfo vet) {
        // Use the fields the repository actually fills
        mNameTextView.setText(vet.getText());
        mMajorTextView.setText(vet.getAnswer());

        mEmailTextView.setText(vet.getEmail() != null ? vet.getEmail() : "No email provided");
        mPhoneTextView.setText(vet.getPhone() != null ? vet.getPhone() : "No phone available");
    }

    // Handle back button clicks
    @Override
    public boolean onSupportNavigateUp() {
        finish(); // Close this activity and return to previous screen
        return true;
    }
}