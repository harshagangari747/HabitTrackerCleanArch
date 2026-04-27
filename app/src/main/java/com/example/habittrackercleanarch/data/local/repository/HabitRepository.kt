package com.example.habittrackercleanarch.data.local.repository

import androidx.compose.animation.core.updateTransition
import kotlin.Exception
import com.example.habittrackercleanarch.data.local.db.HabitDao
import com.example.habittrackercleanarch.domain.model.Habit
import com.example.habittrackercleanarch.domain.repository.IHabitTrackRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.compose
import java.util.Date
import javax.inject.Inject

class HabitTrackRepository @Inject constructor(val dao: HabitDao) : IHabitTrackRepository {
    override suspend fun addNewHabit(name: String) {
        val newHabit = Habit(0, name, emptyList())

        try {
            dao.createNewHabit(newHabit)
        } catch (ex: Exception) {
            throw kotlin.Exception("Error while creating the habit: ${ex.message}")
        }
    }

    override suspend fun markHabitDone(id: Int, date: Date) {
        try {
            var habit:Habit? = null;
            dao.getHabitById(id).collect {
                habit = it
            }
            if (habit != null) {
                val updatedDates = habit.datesAchieved.toMutableList().apply {
                    add(date.time)
                }
                val updatedHabit = habit.copy(datesAchieved = updatedDates)
                dao.updateHabit(updatedHabit)
            } else {
                throw Error("Habit not found")

            }
        } catch (ex: Exception) {
            throw Exception("Error updating the habit: ${ex.message}")
        }
    }

    override suspend fun deleteHabit() {
        TODO("Not yet implemented")
    }

    override suspend fun getHabits(): Flow<List<Habit>> {
        val result = dao.getAllHabits()
        return result
    }

    override suspend fun getHabitById(id: Int): Flow<Habit> {
        val result = dao.getHabitById(id)
        return result
    }
}