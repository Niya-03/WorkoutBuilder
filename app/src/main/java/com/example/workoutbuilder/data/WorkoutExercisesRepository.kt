package com.example.workoutbuilder.data


import androidx.lifecycle.LiveData

class WorkoutExercisesRepository(private val workoutExercisesDao: WorkoutExercisesDao) {

    fun readExercisesForWorkout(workoutId : Int): LiveData<List<Workout_Exercises>> {
        return workoutExercisesDao.getExercisesForWorkout(workoutId)
    }

    //suspend
    fun addWorkoutExercise(workoutExercises: Workout_Exercises) {workoutExercisesDao.insertWorkoutExercise(workoutExercises)}

    fun deleteWhereWorkoutId(workoutId: Int){
        workoutExercisesDao.deleteByWorkoutId(workoutId)
    }


}