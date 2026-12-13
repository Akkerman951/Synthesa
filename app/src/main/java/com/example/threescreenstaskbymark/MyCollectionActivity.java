package com.example.threescreenstaskbymark;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.threescreenstaskbymark.model.Content;

import java.util.Locale;

public class MyCollectionActivity extends MainActivity {

    private static final int[] CARD_IDS = {
            R.id.card_1, R.id.card_2, R.id.card_3, R.id.card_4, R.id.card_5, R.id.card_6
    };
    private static final int[] TITLE_IDS = {
            R.id.title_1, R.id.title_2, R.id.title_3, R.id.title_4, R.id.title_5, R.id.title_6
    };
    private static final int[] RATING_IDS = {
            R.id.rating_1, R.id.rating_2, R.id.rating_3, R.id.rating_4, R.id.rating_5, R.id.rating_6
    };
    private static final int[] STAR_IDS = {
            R.id.star_1, R.id.star_2, R.id.star_3, R.id.star_4, R.id.star_5, R.id.star_6
    };
    private static final int[] FAV_IDS = {
            R.id.fav_1, R.id.fav_2, R.id.fav_3, R.id.fav_4, R.id.fav_5, R.id.fav_6
    };

    private Content[] collectionItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setScreenContent(R.layout.activity_my_collection, DESTINATION_COLLECTION);

        collectionItems = createSampleCollection();
        bindCollectionCards();
        setupCategoryFilters();
    }

    private Content[] createSampleCollection() {
        return new Content[]{
                new Content(
                        "In Rainbows",
                        "Radiohead",
                        Content.CATEGORY_MUSIC,
                        "Alternative · Art Rock",
                        "Melancholy",
                        "United Kingdom",
                        10, 10, 2007,
                        9.5,
                        true,
                        true,
                        "Warm, intricate production with deep emotional contrast across every track.",
                        "Reflects your Melancholy (92%) and Experimental (76%) taste profile."
                ),
                new Content(
                        "Donnie Darko",
                        "Richard Kelly",
                        Content.CATEGORY_MOVIE,
                        "Sci-Fi · Psychological Drama",
                        "Dark",
                        "United States",
                        26, 10, 2001,
                        9.0,
                        true,
                        false,
                        "Atmospheric, unsettling, and strangely poetic.",
                        "Shares themes of isolation and inner conflict with your favorite alternative music."
                ),
                new Content(
                        "Interstellar",
                        "Christopher Nolan",
                        Content.CATEGORY_MOVIE,
                        "Sci-Fi · Drama",
                        "Emotional",
                        "United States",
                        7, 11, 2014,
                        9.8,
                        true,
                        true,
                        "Massive cosmic scale paired with an unforgettable emotional core.",
                        "Aligns with your Emotional (90%) aesthetic affinity and love for atmospheric scores."
                ),
                new Content(
                        "Disintegration",
                        "The Cure",
                        Content.CATEGORY_MUSIC,
                        "Gothic Rock · Post-Punk",
                        "Melancholy",
                        "United Kingdom",
                        2, 5, 1989,
                        9.2,
                        true,
                        false,
                        "Lush, sweeping synths and deeply introspective songwriting.",
                        "Strong match for your Melancholy (92%) and Dark (87%) taste clusters."
                ),
                new Content(
                        "Skins",
                        "Bryan Elsley & Jamie Brittain",
                        Content.CATEGORY_SERIES,
                        "Teen Drama",
                        "Emotional",
                        "United Kingdom",
                        25, 1, 2007,
                        8.7,
                        true,
                        false,
                        "Raw character studies with an iconic indie soundtrack.",
                        "Connects your Emotional (90%) drama preferences with British alternative music."
                ),
                new Content(
                        "Fight Club",
                        "David Fincher",
                        Content.CATEGORY_MOVIE,
                        "Psychological Thriller · Drama",
                        "Dark",
                        "United States",
                        15, 10, 1999,
                        9.6,
                        true,
                        true,
                        "Sharp psychological satire with relentless visual pacing.",
                        "Fits your Dark (87%) and psychological character-driven taste profile."
                )
        };
    }

    private void bindCollectionCards() {
        for (int i = 0; i < collectionItems.length; i++) {
            final Content item = collectionItems[i];
            View card = findViewById(CARD_IDS[i]);
            TextView tvTitle = findViewById(TITLE_IDS[i]);
            TextView tvRating = findViewById(RATING_IDS[i]);
            ImageView ivStar = findViewById(STAR_IDS[i]);
            TextView tvFav = findViewById(FAV_IDS[i]);

            String displayTitle = i == 3 ? item.getCreator() + " - " + item.getTitle() : item.getTitle();
            tvTitle.setText(displayTitle);
            tvRating.setText(String.format(Locale.US, " %.1f", item.getRating()));
            ivStar.setImageLevel((int) Math.round(item.getRating() * 1000.0));
            updateFavoriteHeart(tvFav, item.isFavorite());

            tvFav.setOnClickListener(v -> {
                item.setFavorite(!item.isFavorite());
                updateFavoriteHeart(tvFav, item.isFavorite());
            });

            card.setOnClickListener(v ->
                    startActivity(ContentDetailsActivity.createIntent(this, item)));
        }
    }

    private void updateFavoriteHeart(TextView tvFav, boolean favorite) {
        if (favorite) {
            tvFav.setText("♥");
            tvFav.setTextColor(getColor(R.color.purple_neon));
        } else {
            tvFav.setText("♡");
            tvFav.setTextColor(getColor(R.color.white));
        }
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

    private void applyCategoryFilter(String categoryFilter, TextView selectedChip, TextView[] allChips) {
        for (TextView chip : allChips) {
            boolean isSelected = chip == selectedChip;
            chip.setBackgroundResource(isSelected ? R.drawable.bg_chip_selected : R.drawable.bg_chip);
            chip.setTextColor(getColor(isSelected ? R.color.black : R.color.white));
        }

        for (int i = 0; i < collectionItems.length; i++) {
            View card = findViewById(CARD_IDS[i]);
            boolean visible = categoryFilter == null
                    || categoryFilter.equals(collectionItems[i].getCategory());
            card.setVisibility(visible ? View.VISIBLE : View.GONE);
        }
    }
}
