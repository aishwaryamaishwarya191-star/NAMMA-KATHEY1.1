package com.example.kathey.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.kathey.models.AppData
import com.example.kathey.models.Hero
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.Json
import kotlinx.serialization.decodeFromString

private val Context.dataStore by preferencesDataStore(name = "settings")

class Repository(private val context: Context) {
    private val json = Json { ignoreUnknownKeys = true }

    fun loadData(): AppData {
        val jsonString = context.assets.open("data.json").bufferedReader().use { it.readText() }
        return json.decodeFromString(jsonString)
    }

    val earnedBadges: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[BADGES_KEY] ?: emptySet()
    }

    suspend fun saveBadge(heroId: String) {
        context.dataStore.edit { preferences ->
            val current = preferences[BADGES_KEY] ?: emptySet()
            preferences[BADGES_KEY] = current + heroId
        }
    }

    companion object {
        private val BADGES_KEY = stringSetPreferencesKey("earned_badges")
    }
}
