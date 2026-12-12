package com.example.gamebacklog.presentation.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.gamebacklog.domain.repository.GameRepository
import com.example.gamebacklog.domain.usecase.GetGamesUseCase
import com.example.gamebacklog.domain.usecase.ToggleGameUseCase

fun gameViewModelFactory(repository: GameRepository): ViewModelProvider.Factory = viewModelFactory {
    initializer {
        GameViewModel(GetGamesUseCase(repository), ToggleGameUseCase(repository), createSavedStateHandle())
    }
}
