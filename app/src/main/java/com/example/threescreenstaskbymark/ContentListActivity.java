package com.example.threescreenstaskbymark;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;

import com.example.threescreenstaskbymark.adapter.ContentAdapter;
import com.example.threescreenstaskbymark.databinding.ActivityContentListBinding;
import com.example.threescreenstaskbymark.model.Content;

import java.util.ArrayList;
import java.util.Locale;

public class ContentListActivity extends AppCompatActivity {
    private ActivityContentListBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityContentListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ArrayList<Content> items = SampleCollection.create();
        ContentAdapter adapter = new ContentAdapter(this, new ArrayList<>(items));
        binding.lvContent.setEmptyView(binding.emptyResults);
        binding.lvContent.setAdapter(adapter);

        binding.search.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextChange(String text) {
                String query = text.trim().toLowerCase(Locale.ROOT);
                ArrayList<Content> results = new ArrayList<>();
                for (Content item : items) {
                    if (item.getTitle().toLowerCase(Locale.ROOT).contains(query)
                            || item.getCreator().toLowerCase(Locale.ROOT).contains(query)) {
                        results.add(item);
                    }
                }
                adapter.setNotifyOnChange(false);
                adapter.clear();
                adapter.addAll(results);
                adapter.notifyDataSetChanged();
                return true;
            }

            @Override
            public boolean onQueryTextSubmit(String query) {
                binding.search.clearFocus();
                return true;
            }
        });

        binding.lvContent.setOnItemClickListener((parent, view, position, id) -> {
            Content selected = adapter.getItem(position);
            startActivity(ContentDetailsActivity.createIntent(this, selected));
        });
    }
}
