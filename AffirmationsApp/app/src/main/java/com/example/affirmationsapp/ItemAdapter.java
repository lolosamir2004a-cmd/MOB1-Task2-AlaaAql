package com.example.affirmationsapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.affirmationsapp.databinding.ListItemBinding;

import java.util.List;

public class ItemAdapter extends RecyclerView.Adapter<ItemAdapter.ItemViewHolder> {

    private final Context context;
    private final List<Affirmation> dataset;

    public ItemAdapter(Context context, List<Affirmation> dataset) {
        this.context = context;
        this.dataset = dataset;
    }

    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ListItemBinding itemBinding = ListItemBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new ItemViewHolder(itemBinding);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        Affirmation item = dataset.get(position);
        String text = context.getString(item.getStringResourceId());
        holder.binding.ivAffirmation.setImageResource(item.getImageResourceId());
        holder.binding.ivAffirmation.setContentDescription(text);
        holder.binding.tvAffirmation.setText(text);
    }

    @Override
    public int getItemCount() {
        return dataset.size();
    }

    static class ItemViewHolder extends RecyclerView.ViewHolder {
        final ListItemBinding binding;

        ItemViewHolder(ListItemBinding itemBinding) {
            super(itemBinding.getRoot());
            this.binding = itemBinding;
        }
    }
}