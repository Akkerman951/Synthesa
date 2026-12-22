package com.example.threescreenstaskbymark;

import android.os.Bundle;
import android.view.View;
import android.widget.GridLayout;
import android.widget.TextView;

import com.example.threescreenstaskbymark.databinding.ItemMediaBinding;
import com.example.threescreenstaskbymark.model.Content;

import java.util.Locale;

public class MyCollectionActivity extends MainActivity {
    private CollectionStore collectionStore;
    private GridLayout grid;
    private TextView emptyMessage;
    private String categoryFilter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setScreenContent(R.layout.activity_my_collection, DESTINATION_COLLECTION);
        collectionStore = new CollectionStore(this);
        grid = findViewById(R.id.media_grid);
        emptyMessage = findViewById(R.id.collection_empty);
        setupCategoryFilters();
    }

    @Override
    protected void onResume() {
        super.onResume();
        showCollection();
    }

    private void showCollection() {
        grid.removeAllViews();
        boolean hasCompletedItems = false;

        for (Content item : SampleCollection.create()) {
            collectionStore.load(item);
            if (!item.isCompleted()) {
                continue;
            }

            hasCompletedItems = true;
            if (categoryFilter == null || categoryFilter.equals(item.getCategory())) {
                addCard(item);
            }
        }

        emptyMessage.setText(hasCompletedItems
                ? R.string.collection_filter_empty : R.string.collection_empty);
        emptyMessage.setVisibility(grid.getChildCount() == 0 ? View.VISIBLE : View.GONE);
    }

    private void addCard(Content item) {
        ItemMediaBinding card = ItemMediaBinding.inflate(getLayoutInflater(), grid, false);
        card.mediaTitle.setText(item.getTitle());
        card.mediaRating.setText(String.format(Locale.US, " %.1f", item.getRating()));
        card.mediaStar.setImageLevel((int) Math.round(item.getRating() * 1000.0));
        updateFavoriteHeart(card.mediaFavorite, item.isFavorite());

        card.mediaFavorite.setOnClickListener(v -> {
            item.setFavorite(!item.isFavorite());
            collectionStore.saveFavorite(item);
            updateFavoriteHeart(card.mediaFavorite, item.isFavorite());
        });

        card.getRoot().setOnClickListener(v ->
                startActivity(ContentDetailsActivity.createIntent(this, item)));
        grid.addView(card.getRoot());
    }

    private void updateFavoriteHeart(TextView heart, boolean favorite) {
        heart.setText(favorite ? "♥" : "♡");
        heart.setTextColor(getColor(favorite ? R.color.purple_neon : R.color.white));
    }

    private void setupCategoryFilters() {
        TextView chipAll = findViewById(R.id.collection_all);
        TextView chipMusic = findViewById(R.id.collection_music);
        TextView chipMovies = findViewById(R.id.collection_movies);
        TextView chipSeries = findViewById(R.id.collection_series);
        TextView[] chips = {chipAll, chipMusic, chipMovies, chipSeries};

        chipAll.setOnClickListener(v -> applyCategoryFilter(null, chipAll, chips));
        chipMusic.setOnClickListener(v -> applyCategoryFilter(Content.CATEGORY_MUSIC, chipMusic, chips));
        chipMovies.setOnClickListener(v -> applyCategoryFilter(Content.CATEGORY_MOVIE, chipMovies, chips));
        chipSeries.setOnClickListener(v -> applyCategoryFilter(Content.CATEGORY_SERIES, chipSeries, chips));
    }

    private void applyCategoryFilter(String category, TextView selectedChip, TextView[] chips) {
        categoryFilter = category;
        for (TextView chip : chips) {
            boolean selected = chip == selectedChip;
            chip.setBackgroundResource(selected ? R.drawable.bg_chip_selected : R.drawable.bg_chip);
            chip.setTextColor(getColor(selected ? R.color.black : R.color.white));
        }
        showCollection();
    }
}
