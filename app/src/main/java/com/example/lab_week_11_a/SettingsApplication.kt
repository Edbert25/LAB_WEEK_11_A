package com.example.lab_week_11_a

import android.app.Application

class SettingsApplication : Application() {

    // Properti untuk menyimpan instance SettingsStore
    lateinit var settingsStore: SettingsStore
        private set // Praktik yang baik: membatasi siapa yang bisa mengubahnya

    override fun onCreate() {
        super.onCreate()
        // Inisialisasi SettingsStore dengan konteks aplikasi
        settingsStore = SettingsStore(this)
    }
}
