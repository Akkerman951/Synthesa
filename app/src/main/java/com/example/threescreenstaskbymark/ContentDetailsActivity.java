package com.example.threescreenstaskbymark;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import com.example.threescreenstaskbymark.databinding.ActivityContentDetailsBinding;
import com.example.threescreenstaskbymark.model.Content;

import java.util.Locale;

/**
 * Displays the full details of a {@link Content} item, including metadata, AI taste insight,
 * and an optional personal review.
 */
public class ContentDetailsActivity extends AppCompatActivity {

    public static final String EXTRA_CONTENT = "extra_content";

    private ActivityContentDetailsBinding binding;
    private Content content;
    private CollectionStore collectionStore;

    /**
     * Builds an Intent to open {@link ContentDetailsActivity} for the given {@link Content}.
     */
    public static Intent createIntent(Context context, Content content) {
        Intent intent = new Intent(context, ContentDetailsActivity.class);
        intent.putExtra(EXTRA_CONTENT, content);
        return intent;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityContentDetailsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        content = extractContentFromIntent();
        collectionStore = new CollectionStore(this);
        collectionStore.load(content);
        bindContent();
        setupNavigationAndActions();
    }

    private Content extractContentFromIntent() {
        Object extra = getIntent().getSerializableExtra(EXTRA_CONTENT);
        if (extra instanceof Content) {
            return (Content) extra;
        }
        return createSampleContent();
    }

    private Content createSampleContent() {
        return new Content(
                "Karma Police",
                "Radiohead",
                Content.CATEGORY_MUSIC,
                "Alternative Rock",
                "Melancholy",
                "United Kingdom",
                25,
                8,
                1997,
                9.5,
                true,
                true,
                "Haunting piano progression and an unforgettable outro. One of the defining tracks of the 90s.",
                "Connects strongly with your Melancholy (92%) and Alternative (85%) taste profile through hypnotic tension and bittersweet atmosphere."
        );
    }

    private void bindContent() {
        binding.tvCategory.setText(content.getCategory());
        binding.tvTitle.setText(content.getTitle());
        binding.tvCreator.setText(content.getCreator());
        binding.tvGenre.setText(content.getGenre());
        binding.tvMoodTag.setText(content.getMoodTag());
        binding.tvReleaseDate.setText(content.getFormattedReleaseDate());
        binding.tvCountry.setText(content.getCountry());

        binding.tvRating.setText(String.format(Locale.US, "%.1f / 10", content.getRating()));
        binding.ivRatingStar.setImageLevel((int) Math.round(content.getRating() * 1000.0));

        String initial = content.getTitle().isEmpty()
                ? "◇"
                : content.getTitle().substring(0, 1).toUpperCase(Locale.ROOT);
        binding.tvCoverMonogram.setText(initial);

        updateFavoriteUi();
        updateCompletedUi();
        bindOptionalSection(binding.cardAiInsight, binding.tvAiInsight, content.getAiInsight());
        bindOptionalSection(binding.cardReview, binding.tvReview, content.getReview());
    }

    private void bindOptionalSection(View container, android.widget.TextView textView, String value) {
        if (value == null || value.trim().isEmpty()) {
            container.setVisibility(View.GONE);
        } else {
            container.setVisibility(View.VISIBLE);
            textView.setText(value);
        }
    }

    private void setupNavigationAndActions() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                finish();
            }
        });

        binding.btnBack.setOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());

        binding.btnFavorite.setOnClickListener(v -> {
            content.setFavorite(!content.isFavorite());
            collectionStore.saveFavorite(content);
            updateFavoriteUi();
        });

        binding.tvCompleted.setOnClickListener(v -> {
            content.setCompleted(!content.isCompleted());
            collectionStore.saveCompleted(content);
            updateCompletedUi();
        });
    }

    private void updateFavoriteUi() {
        if (content.isFavorite()) {
            binding.btnFavorite.setText("♥");
            binding.btnFavorite.setTextColor(getColor(R.color.purple_neon));
        } else {
            binding.btnFavorite.setText("♡");
            binding.btnFavorite.setTextColor(getColor(R.color.white));
        }
    }

    private void updateCompletedUi() {
        if (content.isCompleted()) {
            binding.tvCompleted.setText(R.string.collection_completed);
            binding.tvCompleted.setTextColor(getColor(R.color.white));
        } else {
            binding.tvCompleted.setText(R.string.collection_mark_completed);
            binding.tvCompleted.setTextColor(getColor(R.color.text_secondary));
        }
    }
}
