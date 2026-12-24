package com.example.threescreenstaskbymark;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.junit.Assert.assertEquals;

import androidx.lifecycle.Lifecycle;
import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class DiscoverMenuTest {
    @Test
    public void profileMenuShowsAboutAndExitsOnlyAfterConfirmation() {
        try (ActivityScenario<DiscoverActivity> screen = ActivityScenario.launch(DiscoverActivity.class)) {
            onView(withId(R.id.btn_profile)).perform(click());
            onView(withText("Settings")).check(matches(isDisplayed()));
            onView(withText("Exit")).check(matches(isDisplayed()));
            onView(withText("About")).perform(click());
            onView(withText("About Synthesa")).check(matches(isDisplayed()));
            onView(withId(android.R.id.button1)).perform(click());

            onView(withId(R.id.btn_profile)).perform(click());
            onView(withText("Exit")).perform(click());
            onView(withText("Do you want to exit Synthesa?")).check(matches(isDisplayed()));
            onView(withText("No")).perform(click());
            onView(withId(R.id.search_input)).check(matches(isDisplayed()));

            onView(withId(R.id.btn_profile)).perform(click());
            onView(withText("Exit")).perform(click());
            onView(withText("Yes")).perform(click());
            assertEquals(Lifecycle.State.DESTROYED, screen.getState());
        }
    }
}
