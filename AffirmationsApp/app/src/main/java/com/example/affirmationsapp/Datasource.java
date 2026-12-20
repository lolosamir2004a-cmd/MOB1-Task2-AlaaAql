package com.example.affirmationsapp;
import java.util.ArrayList;
import java.util.List;

public class Datasource {
    public List<Affirmation> loadAffirmations() {
        List<Affirmation> list = new ArrayList<>();
        list.add(new Affirmation(R.string.affirmation1, R.drawable.img_1));
        list.add(new Affirmation(R.string.affirmation2, R.drawable.img_2));
        list.add(new Affirmation(R.string.affirmation3, R.drawable.img_3));
        list.add(new Affirmation(R.string.affirmation4, R.drawable.img_4));
        list.add(new Affirmation(R.string.affirmation5, R.drawable.img_5));
        list.add(new Affirmation(R.string.affirmation6, R.drawable.img_6));
        return list;
    }
}