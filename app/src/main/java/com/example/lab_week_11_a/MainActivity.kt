package com.example.lab_week_11_a

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val settingsStore = (application as SettingsApplication).settingsStore

        val settingsViewModel = ViewModelProvider(this, object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                // Memeriksa apakah class yang diminta adalah SettingsViewModel
                if (modelClass.isAssignableFrom(SettingsViewModel::class.java)) {
                    @Suppress("UNCHECKED_CAST")
                    return SettingsViewModel(settingsStore) as T
                }
                // Melemparkan error jika factory ini tidak bisa membuat ViewModel yang diminta
                throw IllegalArgumentException("Unknown ViewModel class")
            }
        })[SettingsViewModel::class.java]

        settingsViewModel.textLiveData.observe(this) { newText ->
            // Update TextView setiap kali data berubah
            findViewById<TextView>(R.id.activity_main_text_view).text = newText
        }

        findViewById<Button>(R.id.activity_main_button).setOnClickListener {
            // Mengambil teks dari EditText dan menyimpannya melalui SettingsViewModel
            val inputText = findViewById<EditText>(R.id.activity_main_edit_text).text.toString()
            settingsViewModel.saveText(inputText)
        }
    }
}
