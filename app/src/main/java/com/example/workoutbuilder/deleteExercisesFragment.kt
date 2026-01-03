package com.example.workoutbuilder

import android.app.AlertDialog
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.core.view.children
import androidx.lifecycle.ViewModelProvider

import com.example.workoutbuilder.data.Exercise
import com.example.workoutbuilder.data.ExerciseViewModel
import com.example.workoutbuilder.data.WorkoutExercisesViewModel
import com.example.workoutbuilder.data.WorkoutViewModel

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [deleteExercisesFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class deleteExercisesFragment : Fragment() {
    private lateinit var exerciseViewModel: ExerciseViewModel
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
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_delete_exercises, container, false)

        val deleteExerciseBtn : Button = view.findViewById(R.id.deleteExerciseBtn)
        val deleteContainer : LinearLayout = view.findViewById(R.id.deleteContainer)

        exerciseViewModel = ViewModelProvider(this).get(ExerciseViewModel::class.java)

        exerciseViewModel.readAllExercises.observe(viewLifecycleOwner) { list ->
            exercisesList = list

            for(element in exercisesList){
                val row = layoutInflater.inflate(
                    R.layout.delete_row_layout,
                    deleteContainer,
                    false)

                val textView : TextView = row.findViewById(R.id.exerciseDeleteName)
                val checkbox : CheckBox = row.findViewById(R.id.checkBox)

                textView.text = element.exerciseName
                checkbox.text = element.id.toString()

                deleteContainer.addView(row)
            }
        }

        deleteExerciseBtn.setOnClickListener {
            val builder = AlertDialog.Builder(requireContext())
            var hasSelected : Boolean = false

            builder.setTitle("Delete")
                .setMessage("Are you sure you want to delete the selected exercises?")
                .setPositiveButton("Yes") { dialog, id ->
                    for(child in deleteContainer.children){
                        val delBox : CheckBox = child.findViewById(R.id.checkBox)

                        if(delBox.isChecked){
                            exerciseViewModel.deleteExerciseById(delBox.text.toString().toInt())
                            hasSelected = true
                        }
                    }

                    if(hasSelected){
                        deleteContainer.removeAllViews()
                    }else{
                        Toast.makeText(requireContext(), "Select exercises to be deleted", Toast.LENGTH_LONG).show()
                    }
                }
                .setNegativeButton("No") { dialog, id ->
                }
            val dialog = builder.create()
            dialog.show()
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
         * @return A new instance of fragment deleteExercisesFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            deleteExercisesFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}