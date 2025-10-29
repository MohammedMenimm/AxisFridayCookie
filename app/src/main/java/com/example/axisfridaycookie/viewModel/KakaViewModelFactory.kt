package com.example.axisfridaycookie.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.axisfridaycookie.repository.KakaRepository

class KakaViewModelFactory(private val repository: KakaRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(KakaViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return KakaViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
