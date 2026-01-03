package com.example.workoutbuilder.data

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


class WorkoutExercisesViewModel(application: Application): AndroidViewModel(application) {

    private val repository: WorkoutExercisesRepository

    init {
        val workoutExercisesDao = WorkoutBuilderDatabase.getDatabase(application).workoutExercisesDao()
        repository = WorkoutExercisesRepository(workoutExercisesDao)

    }

    fun addWorkoutExercise(workoutExercise: Workout_Exercises){
        viewModelScope.launch(Dispatchers.IO){
            repository.addWorkoutExercise(workoutExercise)
        }
    }

    fun getExercisesByWorkoutId(workoutId: Int): LiveData<List<Workout_Exercises>>{

           return repository.readExercisesForWorkout(workoutId)

    }

    fun deleteByWorkoutId(workoutId: Int){
        viewModelScope.launch(Dispatchers.IO){
            repository.deleteWhereWorkoutId(workoutId)
        }
    }

}