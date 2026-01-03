package com.example.workoutbuilder

import android.app.AlertDialog
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.transition.Visibility
import com.example.workoutbuilder.data.Workout
import com.example.workoutbuilder.data.WorkoutViewModel

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [doWorkoutFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class doWorkoutFragment : Fragment() {

    private lateinit var workoutViewModel: WorkoutViewModel
    private lateinit var adapter: WorkoutsAdapter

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

        val view = inflater.inflate(R.layout.fragment_do_workout, container, false)

        workoutViewModel = ViewModelProvider(this)
            .get(WorkoutViewModel::class.java)

        val recyclerView: RecyclerView = view.findViewById(R.id.recycler_view)
        val workoutsAdapter = WorkoutsAdapter(onClick = {
                workout ->
            view.findNavController().navigate(doWorkoutFragmentDirections.actionDoWorkoutFragmentToDetailsFragment(
                workout.id,
                workout.workoutName,
                workout.workoutSets
            ))

        }, onDeleteClick = {workout ->
            val builder = AlertDialog.Builder(requireContext())
            builder .setTitle("Delete")
                .setMessage("Are you sure you want to delete the workout?")
                .setPositiveButton("Yes") { dialog, id ->
                    workoutViewModel.deleteWorkoutById(workout.id)
                }
                .setNegativeButton("No") { dialog, id ->

                }
            val dialog = builder.create()
            dialog.show()

        })


        recyclerView.adapter = workoutsAdapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        workoutViewModel.readAllWorkouts.observe(viewLifecycleOwner) { workouts ->
            val threat : TextView = view.findViewById(R.id.threat)
            if(workouts.size == 0){

               threat.visibility = View.VISIBLE
           }else{
                threat.visibility = View.GONE
           }

            workoutsAdapter.setData(workouts)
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
         * @return A new instance of fragment doWorkoutFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            doWorkoutFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}