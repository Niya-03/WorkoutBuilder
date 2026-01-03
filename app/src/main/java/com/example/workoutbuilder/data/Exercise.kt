package com.example.workoutbuilder.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName="exercises_table")
data class Exercise(
    @PrimaryKey(autoGenerate = true)
    var id: Int,
    @ColumnInfo(name = "exercise_name")
    val exerciseName: String,
    @ColumnInfo(name = "exercise_category")
    val exerciseCategory: String
)
