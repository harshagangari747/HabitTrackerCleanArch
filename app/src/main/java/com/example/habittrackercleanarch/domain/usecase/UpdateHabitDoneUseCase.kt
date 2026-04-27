package com.example.habittrackercleanarch.domain.usecase

import com.example.habittrackercleanarch.domain.repository.IHabitTrackRepository
import java.util.Date
import javax.inject.Inject

class UpdateHabitDoneUseCase @Inject constructor(val repo: IHabitTrackRepository) {
    suspend operator fun invoke(id:Int, date: Date) = repo.markHabitDone(id,date)
}