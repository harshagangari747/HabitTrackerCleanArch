package com.example.habittrackercleanarch.domain.model

import com.example.habittrackercleanarch.data.local.model.HabitDTO
import com.example.habittrackercleanarch.di.App

sealed class AppState<out T> {
    data class Success<T>(val data: List<T>): AppState<List<HabitDTO>>()

    object Loading: AppState<Nothing>()
}