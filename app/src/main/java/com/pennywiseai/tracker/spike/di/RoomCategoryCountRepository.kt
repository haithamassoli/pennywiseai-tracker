package com.pennywiseai.tracker.spike.di

import com.pennywiseai.spikes.di.CategoryCountRepository
import com.pennywiseai.tracker.data.database.dao.CategoryDao
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/** Metro owns this singleton; Hilt only ever reads it from [SpikeAppGraph]. */
@Inject
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class RoomCategoryCountRepository(
    private val categoryDao: CategoryDao,
) : CategoryCountRepository {
    override fun observeVisibleCategoryCount(): Flow<Int> = categoryDao.getVisibleCategories().map { it.size }
}
