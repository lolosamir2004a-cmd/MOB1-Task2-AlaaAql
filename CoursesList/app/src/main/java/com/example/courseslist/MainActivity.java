package com.example.courseslist;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.courseslist.databinding.ActivityMainBinding;
import com.example.courseslist.databinding.ActivityMainBinding;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        List<Topic> topicList = new DataSource().loadTopics();
        binding.rvTopics.setAdapter(new TopicAdapter(this, topicList));
        binding.rvTopics.setHasFixedSize(true);
    }
}