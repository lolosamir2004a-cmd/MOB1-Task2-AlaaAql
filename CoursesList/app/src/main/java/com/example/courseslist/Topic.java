package com.example.courseslist;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;

public class Topic {

    @StringRes
    private final int nameResourceId;

    private final int lessonsCount;

    @DrawableRes
    private final int imageResourceId;

    public Topic(@StringRes int nameResourceId, int lessonsCount, @DrawableRes int imageResourceId) {
        this.nameResourceId = nameResourceId;
        this.lessonsCount = lessonsCount;
        this.imageResourceId = imageResourceId;
    }

    public int getNameResourceId() {
        return nameResourceId;
    }

    public int getLessonsCount() {
        return lessonsCount;
    }

    public int getImageResourceId() {
        return imageResourceId;
    }
}