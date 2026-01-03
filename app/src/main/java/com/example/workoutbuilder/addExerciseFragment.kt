package com.example.workoutbuilder

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.findNavController
import androidx.navigation.ui.onNavDestinationSelected
import com.example.workoutbuilder.data.Exercise
import com.example.workoutbuilder.data.ExerciseViewModel




// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [addExerciseFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class addExerciseFragment : Fragment() {
    private lateinit var exerciseViewModel: ExerciseViewModel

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
        val view = inflater.inflate(R.layout.fragment_add_exercise, container, false)

        exerciseViewModel = ViewModelProvider(this).get(ExerciseViewModel::class.java)

        val addExerciseBtn : Button = view.findViewById(R.id.addExerciseBtn)
        val exerciseNameField : EditText = view.findViewById(R.id.exerciseNameField)
        val exerciseCategorySpinner : Spinner = view.findViewById(R.id.exerciseCategorySpinner)

        addExerciseBtn.setOnClickListener {
            val eName = exerciseNameField.text.toString()

            if(eName.isEmpty()){
                Toast.makeText(requireContext(), "Enter a name for the exercise", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            val eCategory = exerciseCategorySpinner.selectedItem.toString()
            val exercise = Exercise(0, eName, eCategory)

            exerciseViewModel.addExercise(exercise)

            exerciseNameField.setText("")

            Toast.makeText(requireContext(), "Succesfully added!", Toast.LENGTH_LONG).show()
        }

        // Inflate the layout for this fragment
        setHasOptionsMenu(true)

        return view
    }

    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        super.onCreateOptionsMenu(menu, inflater)
        inflater.inflate(R.menu.edit_menu, menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return item.onNavDestinationSelected(requireView().findNavController())
                || super.onOptionsItemSelected(item)
    }


    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment addExerciseFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            addExerciseFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}