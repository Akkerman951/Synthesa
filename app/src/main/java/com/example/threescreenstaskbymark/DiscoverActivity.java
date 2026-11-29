package com.example.threescreenstaskbymark;

import android.os.Bundle;

public class DiscoverActivity extends MainActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setScreenContent(R.layout.activity_discover, DESTINATION_DISCOVER);
    }
}
