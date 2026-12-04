package com.pennywiseai.spikes.di

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.Assisted
import dev.zacsweers.metro.AssistedFactory
import dev.zacsweers.metro.AssistedInject
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metrox.viewmodel.ViewModelAssistedFactory
import dev.zacsweers.metrox.viewmodel.ViewModelAssistedFactoryKey
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

/** A common ViewModel built by Metro: a SavedStateHandle from the platform, a repository from the graph. */
@AssistedInject
class CategorySummaryViewModel(
    @Assisted private val savedStateHandle: SavedStateHandle,
    val repository: CategoryCountRepository,
) : ViewModel() {

    val showHidden: StateFlow<Boolean> = savedStateHandle.getStateFlow(KEY_SHOW_HIDDEN, false)

    val visibleCategoryCount: StateFlow<Int> = repository.observeVisibleCategoryCount()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0)

    fun setShowHidden(show: Boolean) {
        savedStateHandle[KEY_SHOW_HIDDEN] = show
    }

    @AssistedFactory
    @ViewModelAssistedFactoryKey(CategorySummaryViewModel::class)
    @ContributesIntoMap(AppScope::class)
    fun interface Factory : ViewModelAssistedFactory {
        override fun create(extras: CreationExtras): CategorySummaryViewModel = create(extras.createSavedStateHandle())

        fun create(@Assisted savedStateHandle: SavedStateHandle): CategorySummaryViewModel
    }

    private companion object {
        const val KEY_SHOW_HIDDEN = "show_hidden"
    }
}
