package com.example.habittrackercleanarch.data.local.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.habittrackercleanarch.domain.model.Habit
import com.example.habittrackercleanarch.util.Converters

@Database(entities = [Habit::class], version = 1)
@TypeConverters(Converters::class)
abstract class HabitsDB : RoomDatabase() {
    abstract val habitDao: HabitDao

    companion object {
        private lateinit var habitDB: HabitsDB
        fun getInstance(context: Context): HabitsDB {
            if (!::habitDB.isInitialized) {
                habitDB = Room.databaseBuilder(
                    context = context,
                    klass = HabitsDB::class.java,
                    name = "habit_db"
                ).build()

            }
            return habitDB
        }

    }
}
