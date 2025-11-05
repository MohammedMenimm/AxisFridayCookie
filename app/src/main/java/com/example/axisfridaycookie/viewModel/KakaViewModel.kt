package com.example.axisfridaycookie.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.axisfridaycookie.model.Kaka
import com.example.axisfridaycookie.repository.KakaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class KakaViewModel @Inject constructor(private val repository: KakaRepository) : ViewModel() {
    private val _allYears = MutableLiveData<List<Int>>()
    val allYears: LiveData<List<Int>> get() = _allYears

    private val _weekKakas = MutableLiveData<Map<Int, Kaka>>()
    val weekKakas: LiveData<Map<Int, Kaka>> get() = _weekKakas

    fun preloadAllYears() {
        viewModelScope.launch {
            try {
                val years = repository.getAllYears()
                _allYears.value = years

                for (year in years) {
                    repository.getKakasForYear(year)
                }
                println("✅ All years loaded and cached")
            } catch (e: Exception) {
                println("❌ Failed to preload all years: ${e.message}")
            }
        }
    }

    fun selectYear(year: Int) {
        viewModelScope.launch {
            val weekMap = repository.getKakasForYear(year)
            _weekKakas.value = weekMap
        }
    }
}