package com.example.threescreenstaskbymark.model;

import java.io.Serializable;
import java.util.Locale;

/**
 * Represents a cultural work (music, movie, or series) in the application's taste map.
 */
public class Content implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final String CATEGORY_MUSIC = "Music";
    public static final String CATEGORY_MOVIE = "Movie";
    public static final String CATEGORY_SERIES = "Series";
    public static final String CATEGORY_OTHER = "Other";

    public static final double MIN_RATING = 1.0;
    public static final double MAX_RATING = 10.0;
    public static final int MIN_RELEASE_YEAR = 1888;
    public static final int MAX_RELEASE_YEAR = 2030;

    private static final String[] MONTH_NAMES = {
            "", "Jan", "Feb", "Mar", "Apr", "May", "Jun",
            "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
    };

    private String title;
    private String creator;
    private String category;
    private String genre;
    private String moodTag;
    private String country;
    private int releaseDay;
    private int releaseMonth;
    private int releaseYear;
    private double rating;
    private boolean completed;
    private boolean favorite;
    private String review;
    private String aiInsight;

    /**
     * Creates a validated Content instance using setters for every field.
     */
    public Content(
            String title,
            String creator,
            String category,
            String genre,
            String moodTag,
            String country,
            int releaseDay,
            int releaseMonth,
            int releaseYear,
            double rating,
            boolean completed,
            boolean favorite,
            String review,
            String aiInsight
    ) {
        setTitle(title);
        setCreator(creator);
        setCategory(category);
        setGenre(genre);
        setMoodTag(moodTag);
        setCountry(country);
        setReleaseDay(releaseDay);
        setReleaseMonth(releaseMonth);
        setReleaseYear(releaseYear);
        setRating(rating);
        setCompleted(completed);
        setFavorite(favorite);
        setReview(review);
        setAiInsight(aiInsight);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = sanitizeRequiredText(title, "Untitled");
    }

    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
        this.creator = sanitizeRequiredText(creator, "Unknown");
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        if (category == null) {
            this.category = CATEGORY_OTHER;
            return;
        }
        String normalized = category.trim().toLowerCase(Locale.ROOT);
        if ("music".equals(normalized)) {
            this.category = CATEGORY_MUSIC;
        } else if ("movie".equals(normalized) || "movies".equals(normalized)) {
            this.category = CATEGORY_MOVIE;
        } else if ("series".equals(normalized)) {
            this.category = CATEGORY_SERIES;
        } else {
            this.category = CATEGORY_OTHER;
        }
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = sanitizeRequiredText(genre, "General");
    }

    public String getMoodTag() {
        return moodTag;
    }

    public void setMoodTag(String moodTag) {
        this.moodTag = sanitizeRequiredText(moodTag, "Neutral");
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = sanitizeRequiredText(country, "Unknown");
    }

    public int getReleaseDay() {
        return releaseDay;
    }

    public void setReleaseDay(int releaseDay) {
        this.releaseDay = (releaseDay >= 1 && releaseDay <= 31) ? releaseDay : 0;
    }

    public int getReleaseMonth() {
        return releaseMonth;
    }

    public void setReleaseMonth(int releaseMonth) {
        this.releaseMonth = (releaseMonth >= 1 && releaseMonth <= 12) ? releaseMonth : 0;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = (releaseYear >= MIN_RELEASE_YEAR && releaseYear <= MAX_RELEASE_YEAR)
                ? releaseYear
                : 0;
    }

    /**
     * Returns a display-ready release date, omitting unknown day/month parts
     * or returning "Unknown" when the year itself is unknown (0).
     */
    public String getFormattedReleaseDate() {
        if (releaseYear == 0) {
            return "Unknown";
        }
        if (releaseMonth == 0) {
            return String.valueOf(releaseYear);
        }
        if (releaseDay == 0) {
            return MONTH_NAMES[releaseMonth] + " " + releaseYear;
        }
        return releaseDay + " " + MONTH_NAMES[releaseMonth] + " " + releaseYear;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        if (Double.isNaN(rating)) {
            this.rating = MIN_RATING;
        } else if (rating < MIN_RATING) {
            this.rating = MIN_RATING;
        } else if (rating > MAX_RATING) {
            this.rating = MAX_RATING;
        } else {
            this.rating = rating;
        }
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public boolean isFavorite() {
        return favorite;
    }

    public void setFavorite(boolean favorite) {
        this.favorite = favorite;
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = sanitizeOptionalText(review);
    }

    public String getAiInsight() {
        return aiInsight;
    }

    public void setAiInsight(String aiInsight) {
        this.aiInsight = sanitizeOptionalText(aiInsight);
    }

    private String sanitizeRequiredText(String value, String fallback) {
        if (value == null || value.trim().isEmpty()) {
            return fallback;
        }
        return value.trim();
    }

    private String sanitizeOptionalText(String value) {
        return value == null ? "" : value.trim();
    }

    @Override
    public String toString() {
        return title + " by " + creator + " [" + category + ", " + genre + "] ("
                + getFormattedReleaseDate() + ", " + country + ") - "
                + String.format(Locale.US, "%.1f", rating) + "/10";
    }
}
