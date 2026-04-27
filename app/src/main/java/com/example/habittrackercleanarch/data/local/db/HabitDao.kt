package com.example.habittrackercleanarch.data.local.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.habittrackercleanarch.domain.model.Habit
import kotlinx.coroutines.flow.Flow

@Dao
interface HabitDao {
    @Insert(onConflict = OnConflictStrategy.NONE)
    fun createNewHabit(newHabit: Habit)

    @Query("DELETE FROM habit WHERE id = :habitId")
    fun deleteHabit(habitId: Int)

    @Update
    fun updateHabit(habit: Habit)

    @Query("SELECT * FROM habit")
    fun getAllHabits(): Flow<List<Habit>>

    @Query("SELECT * FROM habit where id = :id")
    fun getHabitById(id: Int): Flow<Habit>
}