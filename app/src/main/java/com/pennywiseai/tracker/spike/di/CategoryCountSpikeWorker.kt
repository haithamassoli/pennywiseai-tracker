package com.pennywiseai.tracker.spike.di

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.pennywiseai.spikes.di.CategoryCountRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.flow.first

/** A Hilt worker whose dependency comes from the Metro graph through MetroBridgeModule. */
@HiltWorker
class CategoryCountSpikeWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted workerParams: WorkerParameters,
    internal val repository: CategoryCountRepository,
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
        repository.observeVisibleCategoryCount().first()
        return Result.success()
    }
}
