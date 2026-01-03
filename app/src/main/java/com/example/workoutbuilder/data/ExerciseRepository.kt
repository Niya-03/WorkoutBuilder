package com.example.workoutbuilder.data

import androidx.lifecycle.LiveData

class ExerciseRepository(private val exerciseDao: ExerciseDao) {

    val readAllExercises: LiveData<List<Exercise>> = exerciseDao.readAllExercises()

    //suspend
    fun addExercise(exercise: Exercise) {exerciseDao.addExercise(exercise)}

    fun readSingleExercise(exerciseId: Int) : LiveData<Exercise>{ return exerciseDao.readSingleExercise(exerciseId)}
    fun deleteExerciseById(id: Int){
        exerciseDao.deleteById(id)
    }



}