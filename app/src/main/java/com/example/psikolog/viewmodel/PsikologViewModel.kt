package com.example.psikolog.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.psikolog.data.repository.PsikologRepository
import com.example.psikolog.model.Psikolog
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class PsikologUiState {
    object Loading : PsikologUiState()
    data class Success(val list: List<Psikolog>) : PsikologUiState()
    data class Error(val message: String) : PsikologUiState()
}

class PsikologViewModel(
    private val repository: PsikologRepository = PsikologRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow<PsikologUiState>(PsikologUiState.Loading)
    val uiState: StateFlow<PsikologUiState> = _uiState.asStateFlow()

    init {
        fetchPsikolog()
    }

    fun fetchPsikolog() {
        viewModelScope.launch {
            _uiState.value = PsikologUiState.Loading
            try {
                val response = repository.getPsikolog()
                if (response.isEmpty()) {
                    _uiState.value = PsikologUiState.Error("Data kosong")
                } else {
                    _uiState.value = PsikologUiState.Success(response)
                }
            } catch (e: Exception) {
                _uiState.value = PsikologUiState.Error(e.message ?: "Terjadi kesalahan saat memuat data")
            }
        }
    }
}