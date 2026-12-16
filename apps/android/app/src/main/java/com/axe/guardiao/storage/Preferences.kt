package com.axe.guardiao.storage
import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map
private val Context.settings by preferencesDataStore("guardiao_ui")
class Preferences(private val context: Context) {
    private val largeText = booleanPreferencesKey("large_text")
    val largeTextEnabled = context.settings.data.map { it[largeText] ?: true }
    suspend fun setLargeText(enabled: Boolean) { context.settings.edit { it[largeText] = enabled } }
}
