package com.zybooks.veteranservices.model;
import androidx.annotation.NonNull;

public class InfoDesc {
    private long mId;
    // mText is repurposed to hold the Advisor's Full Name
    private String mText;
    // mAnswer is repurposed to hold the Advisor's Major/Specialty/Subject Area
    private String mAnswer;
    // New fields for contact badges, used in the detail screen
    private String mEmail;
    private String mPhone;
    // Used to group advisors if you implement the Subject feature later
    private long mSubjectId;

    // Constructor (Optional, but good practice)
    public InfoDesc() {
        // Empty constructor required by some libraries
    }

    public long getId() {
        return mId;
    }

    public void setId(long id) {
        mId = id;
    }

    // Renamed getters/setters for clarity in *your* context
    public String getName() {
        return mText;
    }

    public void setName(String name) {
        mText = name;
    }

    public String getMajor() {
        return mAnswer;
    }

    public void setMajor(String major) {
        mAnswer = major;
    }

    // Standard getters/setters for contact info
    public String getEmail() {
        return mEmail;
    }

    public void setEmail(String email) {
        mEmail = email;
    }

    public String getPhone() {
        return mPhone;
    }

    public void setPhone(String phone) {
        mPhone = phone;
    }

    // Original Study Helper fields (keep for consistency with repository structure)
    public String getText() {
        return mText;
    }

    public void setText(String text) {
        mText = text;
    }

    public String getAnswer() {
        return mAnswer;
    }

    public void setAnswer(String answer) {
        mAnswer = answer;
    }

    public long getSubjectId() {
        return mSubjectId;
    }

    public void setSubjectId(long subjectId) {
        mSubjectId = subjectId;
    }
}


// --- Getters and Setters ---

