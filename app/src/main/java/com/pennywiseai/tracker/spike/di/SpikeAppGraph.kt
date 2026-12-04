package com.pennywiseai.tracker.spike.di

import com.pennywiseai.spikes.di.CategoryCountRepository
import com.pennywiseai.spikes.di.CategorySummaryViewModel
import com.pennywiseai.tracker.data.database.PennyWiseDatabase
import com.pennywiseai.tracker.data.database.dao.CategoryDao
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Includes
import dev.zacsweers.metro.Provides
import dev.zacsweers.metrox.viewmodel.ViewModelGraph

/**
 * The spike's Metro graph. Hilt creates and owns it (MetroBridgeModule), lends it
 * Hilt-owned instances through [HiltOwnedBindings], and reads Metro-owned ones back.
 */
@DependencyGraph(AppScope::class)
interface SpikeAppGraph : ViewModelGraph {
    val database: PennyWiseDatabase
    val categoryCountRepository: CategoryCountRepository
    val categorySummaryViewModelFactory: CategorySummaryViewModel.Factory

    // Unscoped: Room caches each DAO inside the database, which Hilt owns.
    @Provides
    fun categoryDao(database: PennyWiseDatabase): CategoryDao = database.categoryDao()

    @DependencyGraph.Factory
    fun interface Factory {
        fun create(@Includes hilt: HiltOwnedBindings): SpikeAppGraph
    }
}

/** Every instance Hilt owns that the Metro graph may use. Metro never constructs these. */
interface HiltOwnedBindings {
    val database: PennyWiseDatabase
}
