package com.example.threescreenstaskbymark;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.threescreenstaskbymark.model.Content;

import org.json.JSONArray;

final class CollectionStore {
    private final SharedPreferences preferences;

    CollectionStore(Context context) {
        preferences = context.getSharedPreferences("collection", Context.MODE_PRIVATE);
    }

    void load(Content item) {
        item.setCompleted(preferences.getBoolean(key(item) + "/completed", false));
        item.setFavorite(preferences.getBoolean(key(item) + "/favorite", item.isFavorite()));
    }

    void saveCompleted(Content item) {
        preferences.edit().putBoolean(key(item) + "/completed", item.isCompleted()).apply();
    }

    void saveFavorite(Content item) {
        preferences.edit().putBoolean(key(item) + "/favorite", item.isFavorite()).apply();
    }

    private String key(Content item) {
        return new JSONArray().put(item.getCategory()).put(item.getTitle())
                .put(item.getCreator()).toString();
    }
}
