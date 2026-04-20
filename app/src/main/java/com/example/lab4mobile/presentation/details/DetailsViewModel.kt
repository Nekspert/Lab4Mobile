package com.example.lab4mobile.presentation.details

import androidx.lifecycle.ViewModel
import com.example.lab4mobile.data.model.Recommendation
import com.example.lab4mobile.data.repository.CityRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class DetailsViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<Recommendation?>(null)
    val uiState: StateFlow<Recommendation?> = _uiState.asStateFlow()

    fun loadRecommendation(recommendationId: Int) {
        _uiState.value = CityRepository.getRecommendationById(recommendationId)
    }
}
