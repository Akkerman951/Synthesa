package com.example.threescreenstaskbymark.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

import com.example.threescreenstaskbymark.R;
import com.example.threescreenstaskbymark.databinding.ItemContentBinding;
import com.example.threescreenstaskbymark.model.Content;

import java.util.ArrayList;

public class ContentAdapter extends ArrayAdapter<Content> {
    public ContentAdapter(Context context, ArrayList<Content> items) {
        super(context, 0, items);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ItemContentBinding binding = ItemContentBinding.inflate(
                LayoutInflater.from(getContext()), parent, false);

        Content item = getItem(position);

        binding.tvTitle.setText(item.getTitle());
        binding.tvCreator.setText(item.getCreator());
        binding.tvRating.setText(getContext().getString(R.string.content_list_rating, item.getRating()));

        return binding.getRoot();
    }
}
