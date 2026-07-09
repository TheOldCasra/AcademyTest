package it.beatcode.academytest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import it.beatcode.academytest.ui.navigation.AcademyTestNavHost
import it.beatcode.academytest.ui.theme.AcademyTestTheme

/**
 * Ported from AcademyTestApp.swift. A single-Activity Compose app: the
 * @main App / WindowGroup / ContentView() trio collapses into one Activity
 * that sets Compose content directly in onCreate.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AcademyTestTheme {
                AcademyTestNavHost()
            }
        }
    }
}
