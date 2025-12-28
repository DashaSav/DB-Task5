package com.example.db_task5.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.util.copy
import com.example.db_task5.data.TranslationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class UiState(
    val input: String = "",
    val translation: String = "",
    val targetLanguage: String = "ru",
    val sourceLanguage: String = "en"
)

class MainViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(UiState())
    val uiState = _uiState.asStateFlow()

    private val repository = TranslationRepository()

    fun onInputChanged(newText: String) {
        _uiState.update { it.copy(input = newText) }
    }

    fun onTranslateClick() {
        viewModelScope.launch {
            val result = repository.getTranslation(
                text = uiState.value.input,
                source = uiState.value.sourceLanguage,
                target = uiState.value.targetLanguage
            )

            _uiState.update { it.copy(translation = result) }
        }
    }

    fun onDirectionChanged() {
        _uiState.update {
            it.copy(
                sourceLanguage = it.targetLanguage,
                targetLanguage = it.sourceLanguage
            )
        }
    }
}
