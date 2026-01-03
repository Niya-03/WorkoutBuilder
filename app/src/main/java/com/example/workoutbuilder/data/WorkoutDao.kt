package com.example.workoutbuilder.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface WorkoutDao {
    @Insert//(onConflict = OnConflictStrategy.IGNORE)
    //suspend
    fun addWorkout(workout: Workout): Long

    @Query("SELECT * FROM workouts_table ORDER BY workout_name ASC")
    fun readAllWorkouts(): LiveData<List<Workout>>

    @Query("DELETE FROM workouts_table WHERE id = :workoutId")
    fun deleteById(workoutId: Int)

    @Query("SELECT * FROM workouts_table where id = :workoutId")
    fun readSingleWorkout(workoutId: Int): Workout
}