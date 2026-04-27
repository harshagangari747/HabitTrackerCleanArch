package com.example.habittrackercleanarch.domain.usecase

import com.example.habittrackercleanarch.domain.repository.IHabitTrackRepository
import javax.inject.Inject

class GetUserHabitsUseCase @Inject constructor(val repo: IHabitTrackRepository) {
    suspend operator fun invoke() = repo.getHabits()
}