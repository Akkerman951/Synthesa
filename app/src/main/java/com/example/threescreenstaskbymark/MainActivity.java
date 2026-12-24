package com.example.threescreenstaskbymark;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.threescreenstaskbymark.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    protected static final int DESTINATION_DISCOVER = 0;
    protected static final int DESTINATION_TASTE = 1;
    protected static final int DESTINATION_COLLECTION = 2;

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        if (getClass().equals(MainActivity.class)) {
            startActivity(new Intent(this, DiscoverActivity.class));
            finish();
        }
    }

    protected final View setScreenContent(int layoutResId, int selectedDestination) {
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        View screen = getLayoutInflater().inflate(layoutResId, binding.screenContainer, false);
        binding.screenContainer.addView(screen);

        binding.navDiscover.setOnClickListener(v -> navigateTo(DiscoverActivity.class));
        binding.navTaste.setOnClickListener(v -> navigateTo(MyTasteActivity.class));
        binding.navCollection.setOnClickListener(v -> navigateTo(MyCollectionActivity.class));

        updateNavigation(selectedDestination);
        return screen;
    }

    private void navigateTo(Class<? extends MainActivity> destinationClass) {
        if (getClass().equals(destinationClass)) {
            return;
        }

        Intent intent = new Intent(this, destinationClass);
        startActivity(intent);
        finish();
    }

    private void updateNavigation(int selectedDestination) {
        binding.navDiscover.setTextColor(getColor(R.color.text_secondary));
        binding.navTaste.setTextColor(getColor(R.color.text_secondary));
        binding.navCollection.setTextColor(getColor(R.color.text_secondary));

        if (selectedDestination == DESTINATION_DISCOVER) {
            binding.navDiscover.setTextColor(getColor(R.color.white));
        } else if (selectedDestination == DESTINATION_TASTE) {
            binding.navTaste.setTextColor(getColor(R.color.white));
        } else if (selectedDestination == DESTINATION_COLLECTION) {
            binding.navCollection.setTextColor(getColor(R.color.white));
        }
    }
}
