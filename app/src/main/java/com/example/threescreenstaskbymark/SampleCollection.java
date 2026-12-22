package com.example.threescreenstaskbymark;

import com.example.threescreenstaskbymark.model.Content;

import java.util.ArrayList;

final class SampleCollection {
    static Content createFeaturedContent() {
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

    static ArrayList<Content> create() {
        ArrayList<Content> items = new ArrayList<>();
        items.add(new Content(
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
        ));
        items.add(new Content(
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
        ));
        items.add(new Content(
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
        ));
        items.add(new Content(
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
        ));
        items.add(new Content(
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
        ));
        items.add(new Content(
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
        ));
        items.add(createFeaturedContent());
        return items;
    }
}
