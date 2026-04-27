package com.example.habittrackercleanarch.presentation.viewmodel

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittrackercleanarch.di.App
import com.example.habittrackercleanarch.domain.model.AppState
import com.example.habittrackercleanarch.domain.model.Habit
import com.example.habittrackercleanarch.domain.usecase.AddNewHabitUseCase
import com.example.habittrackercleanarch.domain.usecase.GetUserHabitsUseCase
import com.example.habittrackercleanarch.domain.usecase.UpdateHabitDoneUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Date

@HiltViewModel
class HabitTrackViewModel @Inject constructor(
    val getUserHabitsUseCase: GetUserHabitsUseCase,
    val addNewHabitUseCase: AddNewHabitUseCase,
    val updateHabitDoneUseCase: UpdateHabitDoneUseCase
) : ViewModel() {

    private val _habitsList = MutableStateFlow<AppState<*>>(AppState.Loading)

    val habitsList: StateFlow<AppState<*>> = _habitsList

    init{
        getUsersHabitList()
    }


    fun getUsersHabitList() {
        viewModelScope.launch(Dispatchers.IO) {

                getUserHabitsUseCase().collect{it->
                    _habitsList.value = AppState.Success(it)
            }
        }
    }

    fun addNewHabit(newHabitName: String){
        viewModelScope.launch(Dispatchers.IO) {
            addNewHabitUseCase(newHabitName)

        }

    }

    fun habitAchieved(id:Int){
        viewModelScope.launch(Dispatchers.IO) {
            updateHabitDoneUseCase(id, Date())


        }
    }
}