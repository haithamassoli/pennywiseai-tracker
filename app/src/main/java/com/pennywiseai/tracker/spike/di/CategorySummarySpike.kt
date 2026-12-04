package com.pennywiseai.tracker.spike.di

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pennywiseai.spikes.di.CategorySummaryViewModel
import dev.zacsweers.metrox.viewmodel.MetroViewModelFactory

/** Provided by MainActivity from its Hilt-injected factory. */
val LocalMetroViewModelFactory = staticCompositionLocalOf<MetroViewModelFactory> {
    error("No MetroViewModelFactory provided")
}

/** How a screen gets a Metro-built common ViewModel: the Activity's store, Metro's factory. */
@Composable
fun CategorySummarySpike(
    viewModel: CategorySummaryViewModel = viewModel(factory = LocalMetroViewModelFactory.current),
) {
    val count by viewModel.visibleCategoryCount.collectAsStateWithLifecycle()
    Text(text = count.toString())
}
