package com.example.workoutbuilder.data


import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase



@Database(entities = [Exercise::class, Workout::class, Workout_Exercises::class], version = 1, exportSchema = false)
abstract class WorkoutBuilderDatabase :RoomDatabase() {
    abstract fun exerciseDao(): ExerciseDao
    abstract fun workoutDao(): WorkoutDao
    abstract fun workoutExercisesDao(): WorkoutExercisesDao

    companion object {
        @Volatile
        private var INSTANCE: WorkoutBuilderDatabase? = null

        fun getDatabase(context: Context): WorkoutBuilderDatabase {
            var tempInstance = INSTANCE
            if(tempInstance!=null){
                return tempInstance
            }
            synchronized(this){
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    WorkoutBuilderDatabase::class.java,
                    "workout_builder_database"
                ).build()
                INSTANCE = instance
                return instance
            }
        }
    }
}