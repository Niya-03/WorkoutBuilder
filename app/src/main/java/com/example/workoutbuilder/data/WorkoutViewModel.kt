package com.example.workoutbuilder.data

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


class WorkoutViewModel(application: Application): AndroidViewModel(application) {

    val readAllWorkouts: LiveData<List<Workout>>
    private val repository: WorkoutRepository

    init {
        val workoutDao = WorkoutBuilderDatabase.getDatabase(application).workoutDao()
        repository = WorkoutRepository(workoutDao)
        readAllWorkouts = repository.readAllWorkouts
    }

    fun addWorkout(workout: Workout, onInserted: (Long) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            val newId = repository.addWorkout(workout)
            withContext(Dispatchers.Main) {
                onInserted(newId)
            }
        }
    }

    fun deleteWorkoutById(id: Int){
        viewModelScope.launch(Dispatchers.IO){
            repository.deleteWorkoutById(id)
        }
    }

}