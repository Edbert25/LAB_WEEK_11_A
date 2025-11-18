package com.example.lab_week_11_a

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel

class PreferenceViewModel(private val preferenceWrapper: PreferenceWrapper) : ViewModel() {

    // Save the text to the shared preferences by calling the wrapper's method
    fun saveText(text: String) {
        preferenceWrapper.saveText(text)
    }

    // Get the text LiveData from the shared preferences through the wrapper
    fun getText(): LiveData<String> {
        return preferenceWrapper.getText()
    }
}
