package com.example.workoutbuilder.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface ExerciseDao {
    @Insert//(onConflict = OnConflictStrategy.IGNORE)
    //suspend
    fun addExercise(exercise: Exercise)

    @Query("SELECT * FROM exercises_table ORDER BY id ASC")
    fun readAllExercises(): LiveData<List<Exercise>>

    @Query("SELECT * FROM exercises_table WHERE id = :exerciseId")
    fun readSingleExercise(exerciseId: Int): LiveData<Exercise>

    @Query("DELETE FROM exercises_table WHERE id = :exerciseId")
    fun deleteById(exerciseId: Int)
}