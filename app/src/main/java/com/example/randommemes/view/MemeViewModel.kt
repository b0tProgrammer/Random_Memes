package com.example.randommemes.view

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.randommemes.repo.MemeRepo
import com.example.randommemes.responses.MemeX
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

// A new state class to manage the list and loading states
data class MemeListState(
    val isLoading: Boolean = false,
    val memes: List<MemeX> = emptyList(),
    val error: String? = null,
    val endReached: Boolean = false // To know when to stop loading more
)

@HiltViewModel
class MemeViewModel @Inject constructor(
    private val memeRepo: MemeRepo
) : ViewModel() {
    var uiState by mutableStateOf(MemeListState())
    private val _events = Channel<UiEvent>()
    val events = _events.receiveAsFlow()

    init {
        loadMemes()
    }

    fun loadMemes() {

        if (uiState.isLoading) return
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null)
            try {
                val newMemes = memeRepo.getMemes(20)
                uiState = uiState.copy(
                    memes = uiState.memes + newMemes,
                    isLoading = false,
                    endReached = newMemes.isEmpty()
                )
            } catch (_: Exception) {
                uiState = uiState.copy(
                    memes = uiState.memes,
                    error = "Could not load memes",
                    isLoading = false,
                )
                _events.send(UiEvent.ShowToast("Could not load memes, Check your internet connection"))
            }
        }
    }

    sealed class UiEvent {
        data class ShowToast(val message: String) : UiEvent()
    }
}
