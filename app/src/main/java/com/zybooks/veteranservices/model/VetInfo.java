package com.zybooks.veteranservices.model;

import androidx.annotation.NonNull;

public class VetInfo {

    private long mId;

    // Title / Name
    private String mText;

    // Description / Major / Detail text
    private String mAnswer;

    // Contact info
    private String mEmail;
    private String mPhone;

    // For grouping (if needed)
    private long mSubjectId;

    public VetInfo() { }

    public long getId() {
        return mId;
    }

    public void setId(long id) {
        mId = id;
    }

    // ---- PRIMARY FIELDS USED BY UI ----
    public String getText() {   // Title
        return mText;
    }

    public void setText(String text) {
        mText = text;
    }

    public String getAnswer() { // Detail description
        return mAnswer;
    }

    public void setAnswer(String answer) {
        mAnswer = answer;
    }

    // ---- CONTACT INFO ----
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

    // ---- GROUPING ----
    public long getSubjectId() {
        return mSubjectId;
    }

    public void setSubjectId(long subjectId) {
        mSubjectId = subjectId;
    }
}
