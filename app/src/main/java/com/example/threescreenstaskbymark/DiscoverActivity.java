package com.example.threescreenstaskbymark;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.ListPopupWindow;

import com.example.threescreenstaskbymark.databinding.ActionProfileBinding;
import com.example.threescreenstaskbymark.databinding.ActivityDiscoverBinding;
import com.example.threescreenstaskbymark.databinding.ItemProfileMenuBinding;
import com.example.threescreenstaskbymark.model.Content;

import java.util.Locale;

public class DiscoverActivity extends MainActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityDiscoverBinding binding = ActivityDiscoverBinding.bind(
                setScreenContent(R.layout.activity_discover, DESTINATION_DISCOVER));
        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayShowTitleEnabled(false);

        binding.searchInput.setOnClickListener(v ->
                startActivity(new Intent(this, ContentListActivity.class)));
        bindFeaturedCard(binding);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        SubMenu actions = menu.addSubMenu(Menu.NONE, R.id.btn_profile, Menu.NONE, R.string.profile_menu);
        getMenuInflater().inflate(R.menu.main_menu, actions);

        ActionProfileBinding profile = ActionProfileBinding.inflate(getLayoutInflater());
        actions.getItem().setActionView(profile.btnProfile)
                .setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS);
        profile.btnProfile.setOnClickListener(anchor -> showProfileMenu(anchor, actions));
        return true;
    }

    // A custom row keeps the English label on the left and the action icon on the right.
    private void showProfileMenu(View anchor, Menu actions) {
        ArrayAdapter<MenuItem> adapter = new ArrayAdapter<MenuItem>(this, 0) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                TextView row = convertView == null
                        ? ItemProfileMenuBinding.inflate(getLayoutInflater(), parent, false).getRoot()
                        : ItemProfileMenuBinding.bind(convertView).getRoot();
                MenuItem item = getItem(position);
                row.setText(item.getTitle());
                row.setCompoundDrawablesRelativeWithIntrinsicBounds(null, null, item.getIcon(), null);
                return row;
            }
        };
        for (int i = 0; i < actions.size(); i++) {
            adapter.add(actions.getItem(i));
        }

        ListPopupWindow popup = new ListPopupWindow(this);
        popup.setAnchorView(anchor);
        popup.setDropDownGravity(Gravity.END);
        popup.setWidth(getResources().getDimensionPixelSize(R.dimen.profile_menu_width));
        popup.setBackgroundDrawable(getDrawable(R.drawable.bg_profile_menu));
        popup.setModal(true);
        popup.setAdapter(adapter);
        popup.setOnItemClickListener((parent, view, position, id) -> {
            popup.dismiss();
            actions.performIdentifierAction(adapter.getItem(position).getItemId(), 0);
        });
        popup.show();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_settings) {
            startActivity(new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                    Uri.fromParts("package", getPackageName(), null)));
            return true;
        } else if (id == R.id.action_about) {
            new AlertDialog.Builder(this, R.style.ThemeOverlay_Synthesa_Dialog)
                    .setTitle(getString(R.string.about_title, getString(R.string.app_name)))
                    .setMessage(R.string.about_message)
                    .setPositiveButton(R.string.about_ok, null)
                    .show();
            return true;
        } else if (id == R.id.action_exit) {
            showExitDialog();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void showExitDialog() {
        new AlertDialog.Builder(this, R.style.ThemeOverlay_Synthesa_Dialog)
                .setTitle(R.string.menu_exit)
                .setMessage(getString(R.string.exit_message, getString(R.string.app_name)))
                .setNegativeButton(R.string.exit_no, null)
                .setPositiveButton(R.string.exit_yes, (dialog, which) -> {
                    if (isTaskRoot()) {
                        finish();
                    } else {
                        // Registration can leave the original login screen below Discover.
                        finishAffinity();
                    }
                })
                .show();
    }

    private void bindFeaturedCard(ActivityDiscoverBinding binding) {
        Content featuredContent = SampleCollection.createFeaturedContent();
        binding.tvFeaturedTitle.setText(featuredContent.getTitle());
        binding.tvFeaturedSubtitle.setText(featuredContent.getGenre());
        binding.tvFeaturedRating.setText(String.format(Locale.US, "☆  %.1f", featuredContent.getRating()));
        binding.cardFeatured.setOnClickListener(v ->
                startActivity(ContentDetailsActivity.createIntent(this, featuredContent)));
    }
}
