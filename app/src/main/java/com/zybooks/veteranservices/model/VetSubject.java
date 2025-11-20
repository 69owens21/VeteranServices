package com.zybooks.veteranservices.model;

import androidx.annotation.NonNull;

/**
 * Represents a Subject or Department area.
 * Used internally by StudyRepository to organize Advisor data.
 */
public class VetSubject {

    private long mId;
    private String mText;
    private long mUpdateTime;

    // Constructor required by the StudyRepository's addStarterData()
    public VetSubject(@NonNull String text) {
        mText = text;
        mUpdateTime = System.currentTimeMillis();
    }

    // --- Getters and Setters ---

    public long getId() {
        return mId;
    }

    public void setId(long id) {
        mId = id;
    }

    public String getText() {
        return mText;
    }

    public void setText(String text) {
        mText = text;
    }

    public long getUpdateTime() {
        return mUpdateTime;
    }

    public void setUpdateTime(long updateTime) {
        mUpdateTime = updateTime;
    }
}