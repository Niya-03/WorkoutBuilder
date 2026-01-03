package com.example.workoutbuilder.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface WorkoutExercisesDao {

    @Insert
     fun insertWorkoutExercise(workoutExercises: Workout_Exercises)

    @Query("""
        SELECT * FROM workout_exercises_table
        WHERE workoutId = :workoutId
    """)
    fun getExercisesForWorkout(workoutId: Int): LiveData<List<Workout_Exercises>>


    @Query("DELETE FROM workout_exercises_table WHERE workoutId = :workoutId")
    fun deleteByWorkoutId(workoutId: Int)
}