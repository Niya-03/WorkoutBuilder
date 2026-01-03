package com.example.workoutbuilder.data

import androidx.lifecycle.LiveData

class WorkoutRepository(private val workoutDao: WorkoutDao) {

    val readAllWorkouts: LiveData<List<Workout>> = workoutDao.readAllWorkouts()

    //suspend
    fun addWorkout(workout: Workout): Long {return workoutDao.addWorkout(workout)}

    fun deleteWorkoutById(id: Int){
        workoutDao.deleteById(id)
    }

    fun getWorkoutById(workoutId: Int){
        workoutDao.readSingleWorkout(workoutId)
    }

}