package com.example.lab4mobile.presentation.category

import androidx.lifecycle.ViewModel
import com.example.lab4mobile.data.model.Recommendation
import com.example.lab4mobile.data.repository.CityRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CategoryViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<List<Recommendation>>(emptyList())
    val uiState: StateFlow<List<Recommendation>> = _uiState.asStateFlow()

    fun loadRecommendations(categoryId: Int) {
        _uiState.value = CityRepository.getRecommendations(categoryId)
    }
}
