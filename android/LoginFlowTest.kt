package com.example.payflow

// Espresso example — PayFlow (sample).
// Demonstrates: view matchers, actions, assertions, one behaviour per test.

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LoginFlowTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(LoginActivity::class.java)

    @Test
    fun loginWithValidCredentials_navigatesToDashboard() {
        onView(withId(R.id.email_field)).perform(typeText("test.user@example.com"))
        onView(withId(R.id.password_field)).perform(typeText("correct-horse-battery-staple"))
        onView(withId(R.id.login_button)).perform(click())

        onView(withId(R.id.dashboard_screen)).check(matches(isDisplayed()))
    }

    @Test
    fun loginWithInvalidPassword_showsError() {
        onView(withId(R.id.email_field)).perform(typeText("test.user@example.com"))
        onView(withId(R.id.password_field)).perform(typeText("wrong-password"))
        onView(withId(R.id.login_button)).perform(click())

        onView(withText("Invalid email or password")).check(matches(isDisplayed()))
    }
}
