package com.lxjonathanxl.android.sextou

import androidx.fragment.app.testing.launchFragmentInContainer
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions
import androidx.test.espresso.assertion.ViewAssertions
import androidx.test.espresso.matcher.ViewMatchers
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PartyDetailFragmentTest {

    @Test
    fun testFragmentUiComponents() {
        // 1. Launch the fragment in a graphical container
        // Use your app's theme so DataBinding/Styles work correctly
        launchFragmentInContainer<PartyDetailFragment>(themeResId = R.style.Theme_Sextou)

        // 2. Interact with the UI using Espresso
        val testTitle = "New Year's Eve Party"

        // Find the EditText (partyTitle), type text into it
        onView(ViewMatchers.withId(R.id.party_title))
            .perform(ViewActions.typeText(testTitle))

        // 3. Verify the result
        // Check if the EditText now contains the text we just typed
        onView(ViewMatchers.withId(R.id.party_title))
            .check(ViewAssertions.matches(ViewMatchers.withText(testTitle)))
    }

    @Test
    fun testRecreation() {
        val scenario = launchFragmentInContainer<PartyDetailFragment>(themeResId = R.style.Theme_Sextou)

        // Simulate screen rotation
        scenario.recreate()

        // Verify that the view is still set up correctly
        onView(ViewMatchers.withId(R.id.party_date)).check(ViewAssertions.matches(ViewMatchers.withText(org.hamcrest.Matchers.containsString("202"))) )
    }
}