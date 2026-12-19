package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.domain.model.AppSettings
import com.example.domain.model.LearningLevel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.academyDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "turbine_academy_prefs"
)

class UserPreferencesRepository(private val context: Context) {
    private object Keys {
        val DARK_THEME = booleanPreferencesKey("dark_theme")
        val SHOW_ENGLISH_TERMS = booleanPreferencesKey("show_english_terms")
        val FONT_SCALE = floatPreferencesKey("font_scale")
        val DEFAULT_ANIM_SPEED = floatPreferencesKey("default_anim_speed")
        val PREFERRED_LEVEL = stringPreferencesKey("preferred_level")
    }

    val settingsFlow: Flow<AppSettings> = context.academyDataStore.data.map { prefs ->
        val levelName = prefs[Keys.PREFERRED_LEVEL] ?: LearningLevel.BEGINNER.name
        AppSettings(
            isDarkTheme = prefs[Keys.DARK_THEME] ?: true,
            showEnglishTerms = prefs[Keys.SHOW_ENGLISH_TERMS] ?: true,
            fontScale = prefs[Keys.FONT_SCALE] ?: 1.0f,
            defaultAnimationSpeed = prefs[Keys.DEFAULT_ANIM_SPEED] ?: 1.0f,
            preferredLevel = runCatching { LearningLevel.valueOf(levelName) }
                .getOrDefault(LearningLevel.BEGINNER)
        )
    }

    suspend fun setDarkTheme(enabled: Boolean) {
        context.academyDataStore.edit { it[Keys.DARK_THEME] = enabled }
    }

    suspend fun setShowEnglishTerms(enabled: Boolean) {
        context.academyDataStore.edit { it[Keys.SHOW_ENGLISH_TERMS] = enabled }
    }

    suspend fun setFontScale(scale: Float) {
        context.academyDataStore.edit { it[Keys.FONT_SCALE] = scale.coerceIn(0.85f, 1.3f) }
    }

    suspend fun setDefaultAnimationSpeed(speed: Float) {
        context.academyDataStore.edit { it[Keys.DEFAULT_ANIM_SPEED] = speed.coerceIn(0.4f, 2.5f) }
    }

    suspend fun setPreferredLevel(level: LearningLevel) {
        context.academyDataStore.edit { it[Keys.PREFERRED_LEVEL] = level.name }
    }
}
