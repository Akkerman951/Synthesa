package com.example.threescreenstaskbymark;

import android.content.Intent;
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

        findViewById(R.id.search_input).setOnClickListener(v ->
                startActivity(new Intent(this, ContentListActivity.class)));
        featuredContent = SampleCollection.createFeaturedContent();
        bindFeaturedCard();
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
