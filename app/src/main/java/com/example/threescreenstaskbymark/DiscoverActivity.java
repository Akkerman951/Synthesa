package com.example.threescreenstaskbymark;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.example.threescreenstaskbymark.model.Content;

import java.util.Locale;

public class DiscoverActivity extends MainActivity {

    private Content featuredContent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setScreenContent(R.layout.activity_discover, DESTINATION_DISCOVER);

        featuredContent = createFeaturedContent();
        bindFeaturedCard();
    }

    private Content createFeaturedContent() {
        return new Content(
                "Nirvana",
                "Nirvana",
                Content.CATEGORY_MUSIC,
                "Rock · Grunge",
                "Melancholy",
                "United States",
                24,
                9,
                1991,
                9.8,
                true,
                true,
                "Raw emotional energy and iconic grunge sound that defined an era.",
                "Matches your Dark (87%) and Melancholy (92%) profile — shares themes of isolation and inner conflict with Donnie Darko."
        );
    }

    private void bindFeaturedCard() {
        View featuredCard = findViewById(R.id.card_featured);
        TextView tvTitle = findViewById(R.id.tv_featured_title);
        TextView tvSubtitle = findViewById(R.id.tv_featured_subtitle);
        TextView tvRating = findViewById(R.id.tv_featured_rating);

        tvTitle.setText(featuredContent.getTitle());
        tvSubtitle.setText(featuredContent.getGenre());
        tvRating.setText(String.format(Locale.US, "☆  %.1f", featuredContent.getRating()));

        featuredCard.setOnClickListener(v ->
                startActivity(ContentDetailsActivity.createIntent(this, featuredContent)));
    }
}
