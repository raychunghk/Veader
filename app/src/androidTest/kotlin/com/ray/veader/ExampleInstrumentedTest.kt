package com.ray.veader

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.ray.veader.presentation.MainActivity
import com.ray.veader.presentation.theme.VeaderTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ComposeUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun myFirstTest() {
        composeTestRule.setContent {
            VeaderTheme {
                MainActivity()
            }
        }
        // Wait for compose to settle
        composeTestRule.waitForIdle()
    }
}
