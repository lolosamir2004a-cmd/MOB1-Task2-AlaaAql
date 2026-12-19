package com.example.courseslist;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.courseslist.databinding.GridItemTopicBinding;

import java.util.List;

public class TopicAdapter extends RecyclerView.Adapter<TopicAdapter.TopicViewHolder> {

    private final Context context;
    private final List<Topic> topics;

    public TopicAdapter(Context context, List<Topic> topics) {
        this.context = context;
        this.topics = topics;
    }

    @NonNull
    @Override
    public TopicViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        GridItemTopicBinding binding = GridItemTopicBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new TopicViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull TopicViewHolder holder, int position) {
        Topic topic = topics.get(position);
        String topicName = context.getString(topic.getNameResourceId());

        holder.binding.ivTopicImage.setImageResource(topic.getImageResourceId());
        holder.binding.ivTopicImage.setContentDescription(topicName);
        holder.binding.tvTopicName.setText(topicName);
        holder.binding.tvLessonsCount.setText(String.valueOf(topic.getLessonsCount()));
    }

    @Override
    public int getItemCount() {
        return topics.size();
    }

    public static class TopicViewHolder extends RecyclerView.ViewHolder {
        final GridItemTopicBinding binding;

        public TopicViewHolder(GridItemTopicBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}