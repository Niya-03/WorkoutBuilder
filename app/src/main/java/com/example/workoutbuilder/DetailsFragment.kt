package com.example.workoutbuilder

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import com.example.workoutbuilder.data.Exercise
import com.example.workoutbuilder.data.ExerciseViewModel
import com.example.workoutbuilder.data.WorkoutExercisesViewModel
import com.example.workoutbuilder.data.WorkoutViewModel
import com.example.workoutbuilder.data.Workout_Exercises

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [DetailsFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class DetailsFragment : Fragment() {

    private var shareText : String = "Check out this workout I made!\n"

    private lateinit var exerciseViewModel: ExerciseViewModel
    private lateinit var workoutExercisesViewModel: WorkoutExercisesViewModel

    private var workoutExercisesList : List<Workout_Exercises> = emptyList()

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
        val view = inflater.inflate(R.layout.fragment_details, container, false)

        val workoutDetailsNameField : TextView = view.findViewById(R.id.workoutDetailsNameField)
        val workoutDetails : TextView = view.findViewById(R.id.workoutDetails)
        val args = DetailsFragmentArgs.fromBundle(requireArguments())
        val workoutId = args.workoutId
        val workoutName = args.workoutName
        val workoutSets = args.workoutSets

        workoutDetailsNameField.text = workoutName

        exerciseViewModel = ViewModelProvider(this)
            .get(ExerciseViewModel::class.java)

        workoutExercisesViewModel = ViewModelProvider(this)
            .get(WorkoutExercisesViewModel::class.java)

        workoutExercisesViewModel
            .getExercisesByWorkoutId(workoutId)
            .observe(viewLifecycleOwner) { exercises ->
                workoutExercisesList = exercises

                if(workoutExercisesList.size != 0){

                    for(element in workoutExercisesList){
                        exerciseViewModel.getSingleExercise(element.exerciseId)
                            .observe(viewLifecycleOwner) { exercise ->
                                workoutDetails.append("${exercise.exerciseName} x ${element.reps}\n")
                                shareText += "${exercise.exerciseName} x ${element.reps}\n"
                            }
                    }
                    workoutDetails.append("Sets: $workoutSets\n\n")
                    shareText += "Sets: $workoutSets\n"
                }
            }

        setHasOptionsMenu(true)

        return view
    }

    private fun getShareIntent() : Intent {
        val shareIntent = Intent(Intent.ACTION_SEND)
        shareIntent.setType("text/plain")
            .putExtra(Intent.EXTRA_TEXT, shareText)
        return shareIntent
    }

    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        super.onCreateOptionsMenu(menu, inflater)
        inflater.inflate(R.menu.share_menu, menu)
        if(getShareIntent().resolveActivity(requireActivity().packageManager)==null){
            menu.findItem(R.id.shareBtn).isVisible = false
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when(item.itemId){
            R.id.shareBtn -> startActivity(getShareIntent())
        }
        return super.onOptionsItemSelected(item)
    }




    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment DetailsFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            DetailsFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}