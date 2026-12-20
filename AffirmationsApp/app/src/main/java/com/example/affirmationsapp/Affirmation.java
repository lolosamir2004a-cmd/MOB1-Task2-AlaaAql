package com.example.affirmationsapp;
public class Affirmation {
    private final int stringResourceId;
    private final int imageResourceId;

    public Affirmation(int stringResourceId, int imageResourceId) {
        this.stringResourceId = stringResourceId;
        this.imageResourceId = imageResourceId;
    }

    public int getStringResourceId() {
        return stringResourceId;
    }

    public int getImageResourceId() {
        return imageResourceId;
    }
}
