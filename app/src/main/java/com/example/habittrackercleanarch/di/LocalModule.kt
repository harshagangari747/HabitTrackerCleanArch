package com.example.habittrackercleanarch.di

import android.content.Context
import com.example.habittrackercleanarch.data.local.db.HabitDao
import com.example.habittrackercleanarch.data.local.db.HabitsDB
import com.example.habittrackercleanarch.data.local.repository.HabitTrackRepository
import com.example.habittrackercleanarch.domain.repository.IHabitTrackRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class LocalModule {

    @Provides
    fun providesMoviesDao(db: HabitsDB): HabitDao {
        return db.habitDao
    }

    @Singleton
    @Provides
    fun providesAppDatabase(@ApplicationContext context: Context): HabitsDB = HabitsDB.getInstance(context)

}


@Module
@InstallIn(SingletonComponent::class)
abstract class RepoModule{
    @Binds
    @Singleton
    abstract  fun bindsRepository(repo: HabitTrackRepository): IHabitTrackRepository

}