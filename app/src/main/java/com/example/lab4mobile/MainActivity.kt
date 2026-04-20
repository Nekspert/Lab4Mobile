package com.example.lab4mobile

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.example.lab4mobile.presentation.main.MainScreen
import com.example.lab4mobile.ui.theme.Lab4MobileTheme
import java.util.Locale

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences("settings", Context.MODE_PRIVATE)
        val lang = prefs.getString("language", "en") ?: "en"
        LocaleUtils.setLocale(this, lang)

        enableEdgeToEdge()
        setContent {
            val windowSizeClass = calculateWindowSizeClass(this)
            var isDarkTheme by rememberSaveable { mutableStateOf(false) }
            var currentLanguage by rememberSaveable { mutableStateOf(lang) }

            Lab4MobileTheme(darkTheme = isDarkTheme) {
                MainScreen(
                    windowSizeClass = windowSizeClass,
                    isDarkTheme = isDarkTheme,
                    onThemeChange = { isDarkTheme = it },
                    currentLanguage = currentLanguage,
                    onLanguageChange = { newLang ->
                        if (currentLanguage != newLang) {
                            prefs.edit().putString("language", newLang).apply()
                            currentLanguage = newLang
                            recreate()
                        }
                    }
                )
            }
        }
    }
}

object LocaleUtils {
    fun setLocale(context: Context, language: String) {
        val locale = Locale(language)
        Locale.setDefault(locale)
        val resources = context.resources
        val configuration = resources.configuration
        configuration.setLocale(locale)
        context.createConfigurationContext(configuration)
        resources.updateConfiguration(configuration, resources.displayMetrics)
    }
}
