package com.example.workoutbuilder

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Spinner
import android.widget.Toast
import androidx.core.view.children
import androidx.lifecycle.ViewModelProvider
import com.example.workoutbuilder.data.Exercise
import com.example.workoutbuilder.data.ExerciseViewModel
import com.example.workoutbuilder.data.SpinnerItem
import com.example.workoutbuilder.data.Workout
import com.example.workoutbuilder.data.WorkoutExercisesViewModel
import com.example.workoutbuilder.data.WorkoutViewModel
import com.example.workoutbuilder.data.Workout_Exercises

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [addWorkoutFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class addWorkoutFragment : Fragment() {

    private lateinit var exerciseViewModel: ExerciseViewModel
    private lateinit var workoutViewModel: WorkoutViewModel

    private lateinit var workoutExercisesViewModel: WorkoutExercisesViewModel

    private var exercisesList : List<Exercise> = emptyList()


    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_add_workout, container, false)

        val addExerciseBtn : Button = view.findViewById(R.id.addExerciseToWorkoutBtn)
        val addWorkoutBtn : Button = view.findViewById(R.id.addWorkoutBtn)
        val exercisesContainer : LinearLayout = view.findViewById(R.id.exercisesContainer)
        val workoutNameField : EditText = view.findViewById(R.id.workoutNameField)
        val workoutCategorySpinner : Spinner = view.findViewById(R.id.workoutCategorySpinner)
        val workoutSetsField : EditText = view.findViewById(R.id.workoutSetsField)

        exerciseViewModel = ViewModelProvider(this)
            .get(ExerciseViewModel::class.java)

        workoutViewModel = ViewModelProvider(this)
            .get(WorkoutViewModel::class.java)

        workoutExercisesViewModel = ViewModelProvider(this)
            .get(WorkoutExercisesViewModel::class.java)

        exerciseViewModel.readAllExercises.observe(viewLifecycleOwner) { list ->
            exercisesList = list
        }

        workoutSetsField.setOnFocusChangeListener { v, hasFocus ->
            if (hasFocus) {
                Toast.makeText(requireContext(), "Make sure you write a valid number", Toast.LENGTH_SHORT).show()
            }
        }

        addExerciseBtn.setOnClickListener {
            if(exercisesList.isEmpty()){
                Toast.makeText(requireContext(), "No available exercises. Go create them first.", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            val row = layoutInflater.inflate(
                R.layout.exercise_row_layout,
                exercisesContainer,
                false)

            val spinner : Spinner = row.findViewById(R.id.exerciseSpinner)

            val spinnerItems = exercisesList.map { SpinnerItem(it.id, it.exerciseName)}

            val adapter = ArrayAdapter(
                requireContext(),
                android.R.layout.simple_spinner_item,
                spinnerItems
            )
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinner.adapter = adapter

            exercisesContainer.addView(row)
        }

        addWorkoutBtn.setOnClickListener {

                val workoutName = workoutNameField.text.toString()
                val workoutCategory = workoutCategorySpinner.selectedItem.toString()
                val workoutSets = workoutSetsField.text.toString()

                if(workoutName.isEmpty()){
                    Toast.makeText(requireContext(), "Enter a name for the workout!", Toast.LENGTH_LONG).show()
                    return@setOnClickListener
                }

                if(workoutSets.toIntOrNull() == null || workoutSets.toInt() <= 0){
                    Toast.makeText(requireContext(), "Enter valid sets number!", Toast.LENGTH_LONG).show()
                    return@setOnClickListener
                }

                if(exercisesContainer.childCount == 0){
                    Toast.makeText(requireContext(), "Enter exercises!", Toast.LENGTH_LONG).show()
                    return@setOnClickListener
                }

                for(child in exercisesContainer.children){
                    val repsField : EditText = child.findViewById(R.id.repsField)
                    val reps = repsField.text.toString().toIntOrNull()
                    if( reps == null || reps <= 0){
                        Toast.makeText(requireContext(), "Enter valid reps!", Toast.LENGTH_LONG).show()
                        return@setOnClickListener
                    }
                }

                val toAdd = Workout(0, workoutName, workoutCategory, workoutSets.toInt())

                workoutViewModel.addWorkout(toAdd){newWorkoutId ->

                val workoutId = newWorkoutId

                for ( exercise in exercisesContainer.children){
                    val spinner : Spinner = exercise.findViewById(R.id.exerciseSpinner)
                    val repsField : EditText = exercise.findViewById(R.id.repsField)

                    val selectedItem = spinner.selectedItem as SpinnerItem
                    val exerciseId = selectedItem.id
                    val exerciseReps = repsField.text.toString().toInt()

                    val exerciseToAdd = Workout_Exercises(0, workoutId.toInt(), exerciseId.toInt(), exerciseReps.toInt())

                    workoutExercisesViewModel.addWorkoutExercise(exerciseToAdd)
                }

                workoutNameField.setText("")
                workoutSetsField.setText("")
                exercisesContainer.removeAllViews()

                Toast.makeText(requireContext(), "Succesfully added!", Toast.LENGTH_LONG).show()
            }






        }

        return view
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment addWorkoutFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            addWorkoutFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}