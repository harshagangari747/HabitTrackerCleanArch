package com.example.habittrackercleanarch.domain.repository

import android.R
import com.example.habittrackercleanarch.domain.model.Habit
import kotlinx.coroutines.flow.Flow
import java.util.Date

interface IHabitTrackRepository {

    suspend fun addNewHabit(name: String)

    suspend fun markHabitDone(id: Int, date: Date)

    suspend fun deleteHabit()

    suspend fun getHabits(): Flow<List<Habit>>

    suspend fun getHabitById(id: Int): Flow<Habit>
}