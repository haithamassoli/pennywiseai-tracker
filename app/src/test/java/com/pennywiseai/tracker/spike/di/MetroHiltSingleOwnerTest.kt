package com.pennywiseai.tracker.spike.di

import android.content.Context
import androidx.lifecycle.SavedStateHandle
import com.pennywiseai.tracker.DaggerPennyWiseApplication_HiltComponents_SingletonC
import dagger.hilt.EntryPoints
import dagger.hilt.android.internal.modules.ApplicationContextModule
import io.mockk.mockk
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNotSame
import org.junit.Assert.assertSame
import org.junit.Test

/**
 * Builds the app's real Hilt singleton component and checks that each scoped
 * instance on either side of the Hilt/Metro boundary has exactly one owner.
 */
class MetroHiltSingleOwnerTest {

    private val context = mockk<Context>(relaxed = true)
    private val hilt = EntryPoints.get(
        DaggerPennyWiseApplication_HiltComponents_SingletonC.builder()
            .applicationContextModule(ApplicationContextModule(context))
            .build(),
        MetroBridgeEntryPoint::class.java,
    )

    @Test
    fun hiltOwnsTheDatabaseAndTheGraph() {
        val graph = hilt.spikeAppGraph()

        assertSame(graph, hilt.spikeAppGraph())
        assertSame(hilt.database(), graph.database)
        assertSame(hilt.database().categoryDao(), graph.database.categoryDao())
    }

    @Test
    fun metroOwnsTheRepositoryAndTheViewModelFactory() {
        val graph = hilt.spikeAppGraph()

        assertSame(graph.categoryCountRepository, hilt.categoryCountRepository())
        assertSame(hilt.categoryCountRepository(), hilt.categoryCountRepository())
        assertSame(graph.metroViewModelFactory, hilt.metroViewModelFactory())
    }

    @Test
    fun commonViewModelsShareTheMetroRepository() {
        val graph = hilt.spikeAppGraph()
        val first = graph.categorySummaryViewModelFactory.create(SavedStateHandle())
        val second = graph.categorySummaryViewModelFactory.create(SavedStateHandle())

        assertNotSame(first, second)
        assertSame(hilt.categoryCountRepository(), first.repository)
        assertSame(first.repository, second.repository)
    }

    @Test
    fun hiltWorkerGetsTheMetroRepository() {
        val worker = hilt.hiltWorkerFactory().createWorker(
            context,
            CategoryCountSpikeWorker::class.java.name,
            mockk(relaxed = true),
        ) as CategoryCountSpikeWorker?

        assertNotNull(worker)
        assertSame(hilt.spikeAppGraph().categoryCountRepository, worker!!.repository)
    }
}
