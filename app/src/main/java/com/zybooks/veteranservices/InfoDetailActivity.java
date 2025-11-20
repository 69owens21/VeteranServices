package com.zybooks.veteranservices;

import android.os.Bundle;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.zybooks.veteranservices.model.InfoDesc;
import com.zybooks.veteranservices.repo.InfoRepository;

public class InfoDetailActivity extends AppCompatActivity {

    private TextView titleTextView;
    private TextView detailTextView;
    private TextView emailLabelTextView;
    private TextView emailTextView;
    private TextView phoneLabelTextView;
    private TextView phoneTextView;

    public static final String EXTRA_INFO_ID = "com.zybooks.veteranserivces.vet_id";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info_detail);

        // Set up the Toolbar as the ActionBar
        Toolbar toolbar = findViewById(R.id.advisor_detail_toolbar);
        setSupportActionBar(toolbar);

        // Enable back button in action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        // Initialize views
        titleTextView = findViewById(R.id.title_text_view);
        detailTextView = findViewById(R.id.detail_text_view);
        emailLabelTextView = findViewById(R.id.email_label_text_view);
        emailTextView = findViewById(R.id.email_text_view);
        phoneLabelTextView = findViewById(R.id.phone_label_text_view);
        phoneTextView = findViewById(R.id.phone_text_view);

        detailTextView.setMovementMethod(new ScrollingMovementMethod());

        // Get info ID
        long infoId = getIntent().getLongExtra(EXTRA_INFO_ID, -1);

        if (infoId == -1) {
            setTitle("Info Not Found");
            return;
        }

        InfoDesc infoDesc = InfoRepository.getInstance(getApplicationContext()).getInfo(infoId);

        if (infoDesc == null) {
            setTitle("Info Not Found");
            return;
        }

        // Set main content
        setTitle(infoDesc.getText());
        titleTextView.setText(infoDesc.getText());

        detailTextView.setText(Html.fromHtml(infoDesc.getAnswer(), Html.FROM_HTML_MODE_LEGACY));
        detailTextView.setMovementMethod(LinkMovementMethod.getInstance());

        // Conditional email
        if (infoDesc.getEmail() == null || infoDesc.getEmail().trim().isEmpty()) {
            emailLabelTextView.setVisibility(View.GONE);
            emailTextView.setVisibility(View.GONE);
        } else {
            emailLabelTextView.setVisibility(View.VISIBLE);
            emailTextView.setVisibility(View.VISIBLE);
            emailTextView.setText(infoDesc.getEmail());
        }

        // Conditional phone
        if (infoDesc.getPhone() == null || infoDesc.getPhone().trim().isEmpty()) {
            phoneLabelTextView.setVisibility(View.GONE);
            phoneTextView.setVisibility(View.GONE);
        } else {
            phoneLabelTextView.setVisibility(View.VISIBLE);
            phoneTextView.setVisibility(View.VISIBLE);
            phoneTextView.setText(infoDesc.getPhone());
        }
    }

    // Handle back button clicks
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}