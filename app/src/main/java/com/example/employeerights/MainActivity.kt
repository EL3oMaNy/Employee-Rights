package com.example.employeerights

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.employeerights.ui.LocalDarkTheme
import com.example.employeerights.ui.LocalThemeToggle
import com.example.employeerights.ui.navigation.NavGraph
import com.example.employeerights.ui.theme.EmployeeRightsTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val sharedPreferences = getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
            val savedTheme = sharedPreferences.getBoolean("is_dark_mode", false)

            var isDarkMode by remember { mutableStateOf(savedTheme) }

            val toggleTheme: () -> Unit = {
                isDarkMode = !isDarkMode
                sharedPreferences.edit().putBoolean("is_dark_mode", isDarkMode).apply()
            }

            CompositionLocalProvider(
                LocalDarkTheme provides isDarkMode,
                LocalThemeToggle provides toggleTheme
            ) {
                EmployeeRightsTheme {
                    androidx.compose.material3.Surface(
                        modifier = androidx.compose.ui.Modifier.fillMaxSize(),
                        color = com.example.employeerights.ui.AppColors.background
                    ) {
                        NavGraph()
                    }
                }
            }
        }
    }
}