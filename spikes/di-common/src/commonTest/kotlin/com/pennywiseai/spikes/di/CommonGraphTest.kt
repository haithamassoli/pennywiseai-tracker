package com.pennywiseai.spikes.di

import androidx.lifecycle.SavedStateHandle
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import dev.zacsweers.metro.createGraph
import dev.zacsweers.metrox.viewmodel.ViewModelGraph
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotSame
import kotlin.test.assertSame
import kotlin.test.assertTrue

@DependencyGraph(AppScope::class)
interface CommonTestGraph : ViewModelGraph {
    val repository: CategoryCountRepository
    val summaryFactory: CategorySummaryViewModel.Factory

    @Provides
    @SingleIn(AppScope::class)
    fun repository(): CategoryCountRepository = object : CategoryCountRepository {
        override fun observeVisibleCategoryCount(): Flow<Int> = flowOf(3)
    }
}

class CommonGraphTest {

    @Test
    fun viewModelsShareTheGraphScopedRepository() {
        val graph = createGraph<CommonTestGraph>()
        val first = graph.summaryFactory.create(SavedStateHandle())
        val second = graph.summaryFactory.create(SavedStateHandle(mapOf("show_hidden" to true)))

        assertNotSame(first, second)
        assertSame(graph.repository, first.repository)
        assertSame(first.repository, second.repository)
        assertEquals(false, first.showHidden.value)
        assertEquals(true, second.showHidden.value)
        assertSame(graph.metroViewModelFactory, graph.metroViewModelFactory)
        assertTrue(graph.metroViewModelFactory is SpikeViewModelFactory)
    }
}
