package com.example.lab4mobile.presentation.category

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lab4mobile.R
import com.example.lab4mobile.ui.components.RecommendationCard

@Composable
fun CategoryScreen(
    categoryId: Int?,
    onRecommendationClick: (Int) -> Unit,
    viewModel: CategoryViewModel = viewModel()
) {
    val recommendations by viewModel.uiState.collectAsState()

    LaunchedEffect(categoryId) {
        categoryId?.let { viewModel.loadRecommendations(it) }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(dimensionResource(id = R.dimen.padding_medium)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.padding_medium))
    ) {
        items(recommendations) { recommendation ->
            RecommendationCard(
                recommendation = recommendation,
                onClick = { onRecommendationClick(recommendation.id) }
            )
        }
    }
}
