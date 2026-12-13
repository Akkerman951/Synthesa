package com.example.threescreenstaskbymark;

import com.example.threescreenstaskbymark.model.Content;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Unit tests for {@link Content} validation rules and date formatting.
 */
public class ContentTest {

    @Test
    public void validContent_preservesTrimmedValuesAndFullDate() {
        Content content = new Content(
                "  Karma Police ",
                " Radiohead ",
                "music",
                " Alternative Rock ",
                " Melancholy ",
                " United Kingdom ",
                25, 8, 1997,
                9.5,
                true,
                true,
                " Iconic track ",
                " Matches your melancholy taste "
        );

        assertEquals("Karma Police", content.getTitle());
        assertEquals("Radiohead", content.getCreator());
        assertEquals(Content.CATEGORY_MUSIC, content.getCategory());
        assertEquals("Alternative Rock", content.getGenre());
        assertEquals("Melancholy", content.getMoodTag());
        assertEquals("United Kingdom", content.getCountry());
        assertEquals("25 Aug 1997", content.getFormattedReleaseDate());
        assertEquals(9.5, content.getRating(), 0.001);
        assertTrue(content.isCompleted());
        assertTrue(content.isFavorite());
        assertEquals("Iconic track", content.getReview());
        assertEquals("Matches your melancholy taste", content.getAiInsight());
        assertTrue(content.toString().contains("Karma Police by Radiohead"));
    }

    @Test
    public void invalidFields_applyFallbacksAndClampRating() {
        Content content = new Content(
                "   ",
                null,
                "podcast",
                "",
                " ",
                null,
                40, 13, 1700,
                15.4,
                false,
                false,
                null,
                null
        );

        assertEquals("Untitled", content.getTitle());
        assertEquals("Unknown", content.getCreator());
        assertEquals(Content.CATEGORY_OTHER, content.getCategory());
        assertEquals("General", content.getGenre());
        assertEquals("Neutral", content.getMoodTag());
        assertEquals("Unknown", content.getCountry());
        assertEquals(0, content.getReleaseDay());
        assertEquals(0, content.getReleaseMonth());
        assertEquals(0, content.getReleaseYear());
        assertEquals("Unknown", content.getFormattedReleaseDate());
        assertEquals(10.0, content.getRating(), 0.001);
        assertFalse(content.isCompleted());
        assertFalse(content.isFavorite());
        assertEquals("", content.getReview());
        assertEquals("", content.getAiInsight());

        content.setRating(-3.0);
        assertEquals(1.0, content.getRating(), 0.001);

        content.setRating(Double.NaN);
        assertEquals(1.0, content.getRating(), 0.001);
    }

    @Test
    public void releaseDateFormatting_handlesYearOnlyAndMonthYear() {
        Content yearOnly = new Content(
                "Donnie Darko", "Richard Kelly", "Movies", "Sci-Fi",
                "Dark", "USA", 0, 0, 2001, 9.0, true, false, "", ""
        );
        assertEquals(Content.CATEGORY_MOVIE, yearOnly.getCategory());
        assertEquals("2001", yearOnly.getFormattedReleaseDate());

        yearOnly.setReleaseMonth(10);
        assertEquals("Oct 2001", yearOnly.getFormattedReleaseDate());
    }
}
