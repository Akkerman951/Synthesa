package com.example.threescreenstaskbymark;

import android.os.Bundle;

public class MyTasteActivity extends MainActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setScreenContent(R.layout.activity_my_taste, DESTINATION_TASTE);
    }
}
