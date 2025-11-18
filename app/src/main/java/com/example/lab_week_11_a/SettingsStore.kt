package com.example.lab_week_11_a

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Membuat extension property pada Context untuk membuat dan mengakses DataStore.
// Ini memastikan hanya ada satu instance DataStore per aplikasi.
// Data akan disimpan di: /data/data/com.example.lab_week_11_a/files/datastore/settingsStore.preferences_pb
val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settingsStore")

class SettingsStore(private val context: Context) {

    // Kunci untuk mengakses data teks di dalam DataStore.
    companion object {
        val KEY_TEXT = stringPreferencesKey("key_text")
    }

    // Flow untuk membaca nilai teks.
    // Flow akan secara otomatis memancarkan nilai baru setiap kali data dengan KEY_TEXT berubah.
    val textFlow: Flow<String> = context.dataStore.data
        .map { preferences ->
            // Mengambil nilai string, jika tidak ada, kembalikan string kosong.
            preferences[KEY_TEXT] ?: ""
        }

    // Fungsi suspend untuk menyimpan teks ke DataStore secara asinkron.
    suspend fun saveText(text: String) {
        context.dataStore.edit { preferences ->
            preferences[KEY_TEXT] = text
        }
    }
}
