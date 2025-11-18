package com.example.lab_week_11_a

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class SettingsViewModel(private val settingsStore: SettingsStore) : ViewModel() {

    // LiveData privat untuk menampung nilai dari DataStore
    private val _textLiveData = MutableLiveData<String>()
    // LiveData publik yang hanya bisa dibaca (immutable) untuk diobservasi oleh UI
    val textLiveData: LiveData<String> = _textLiveData

    init {
        // Meluncurkan coroutine dalam scope ViewModel untuk mengobservasi perubahan data
        viewModelScope.launch {
            // Menggunakan .collect pada Flow untuk mendengarkan setiap pembaruan data
            settingsStore.textFlow.collect { newText ->
                // Mengupdate nilai LiveData setiap kali ada data baru dari Flow
                _textLiveData.value = newText
            }
        }
    }

    // Fungsi untuk menyimpan teks ke DataStore
    fun saveText(text: String) {
        // Meluncurkan coroutine dalam scope ViewModel untuk operasi I/O (menyimpan data)
        viewModelScope.launch {
            settingsStore.saveText(text)
        }
    }
}
