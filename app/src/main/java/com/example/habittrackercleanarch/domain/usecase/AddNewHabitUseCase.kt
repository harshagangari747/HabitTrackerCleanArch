package com.example.habittrackercleanarch.domain.usecase

import com.example.habittrackercleanarch.domain.repository.IHabitTrackRepository
import javax.inject.Inject

class AddNewHabitUseCase @Inject constructor(val repo: IHabitTrackRepository) {
    suspend operator fun invoke(newHabitName:String,)= repo.addNewHabit(newHabitName)
}