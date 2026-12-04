package com.pennywiseai.tracker.spike.di

import androidx.hilt.work.HiltWorkerFactory
import com.pennywiseai.spikes.di.CategoryCountRepository
import com.pennywiseai.tracker.data.database.PennyWiseDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.zacsweers.metro.createGraphFactory
import dev.zacsweers.metrox.viewmodel.MetroViewModelFactory
import javax.inject.Inject
import javax.inject.Singleton

/**
 * The Hilt side of the boundary. Hilt owns the Metro graph as a singleton; bindings
 * read back from the graph stay unscoped here so the graph remains their only owner.
 */
@Module
@InstallIn(SingletonComponent::class)
object MetroBridgeModule {

    @Provides
    @Singleton
    fun spikeAppGraph(hilt: HiltOwnedBindingsImpl): SpikeAppGraph =
        createGraphFactory<SpikeAppGraph.Factory>().create(hilt)

    @Provides
    fun categoryCountRepository(graph: SpikeAppGraph): CategoryCountRepository = graph.categoryCountRepository

    @Provides
    fun metroViewModelFactory(graph: SpikeAppGraph): MetroViewModelFactory = graph.metroViewModelFactory
}

class HiltOwnedBindingsImpl @Inject constructor(
    override val database: PennyWiseDatabase,
) : HiltOwnedBindings

/** Lets the single-owner test read the real Hilt singleton component. */
@EntryPoint
@InstallIn(SingletonComponent::class)
interface MetroBridgeEntryPoint {
    fun database(): PennyWiseDatabase
    fun spikeAppGraph(): SpikeAppGraph
    fun categoryCountRepository(): CategoryCountRepository
    fun metroViewModelFactory(): MetroViewModelFactory
    fun hiltWorkerFactory(): HiltWorkerFactory
}
