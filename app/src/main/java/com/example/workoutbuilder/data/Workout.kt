package com.example.workoutbuilder.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName="workouts_table")

data class Workout(
    @PrimaryKey(autoGenerate = true)
    var id: Int,
    @ColumnInfo(name = "workout_name")
    val workoutName: String,
    @ColumnInfo(name = "workout_category")
    val workoutCategory: String,
    @ColumnInfo(name = "workout_sets")
    val workoutSets: Int
)
