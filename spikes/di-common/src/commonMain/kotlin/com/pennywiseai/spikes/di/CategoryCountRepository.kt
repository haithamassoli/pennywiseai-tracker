package com.pennywiseai.spikes.di

import kotlinx.coroutines.flow.Flow

/**
 * Common port for the spike's repository chain. The Android implementation reads
 * the real Room DAO and is bound in :app's Metro graph.
 */
interface CategoryCountRepository {
    fun observeVisibleCategoryCount(): Flow<Int>
}
