package com.example.workoutbuilder.data

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


class ExerciseViewModel(application: Application): AndroidViewModel(application) {

    val readAllExercises: LiveData<List<Exercise>>
    private val repository: ExerciseRepository

    init {
        val exerciseDao = WorkoutBuilderDatabase.getDatabase(application).exerciseDao()
        repository = ExerciseRepository(exerciseDao)
        readAllExercises = repository.readAllExercises
    }

    fun addExercise(exercise:Exercise){
        viewModelScope.launch(Dispatchers.IO){
            repository.addExercise(exercise)
        }
    }

    fun getSingleExercise(exerciseId: Int) : LiveData<Exercise>
    {
        return repository.readSingleExercise(exerciseId)
    }

    fun deleteExerciseById(id: Int){
        viewModelScope.launch(Dispatchers.IO){
            repository.deleteExerciseById(id)
        }
    }

}