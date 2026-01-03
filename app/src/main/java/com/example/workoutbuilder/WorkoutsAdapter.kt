package com.example.workoutbuilder

/*import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.workoutbuilder.data.Workout


class WorkoutsAdapter(private val workoutsDataSet: List<Workout>) :
    RecyclerView.Adapter<WorkoutsAdapter.ViewHolder>() {



    /**
     * Provide a reference to the type of views that you are using
     * (custom ViewHolder)
     */
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val workout_txt : TextView


        init {
            // Define click listener for the ViewHolder's View
            workout_txt = view.findViewById(R.id.workout_txt)
        }
    }


    // Create new views (invoked by the layout manager)
    override fun onCreateViewHolder(viewGroup: ViewGroup, viewType: Int): ViewHolder {
        // Create a new view, which defines the UI of the list item
        val view = LayoutInflater.from(viewGroup.context)
            .inflate(R.layout.text_row_item, viewGroup, false)


        return ViewHolder(view)
    }


    // Replace the contents of a view (invoked by the layout manager)
    override fun onBindViewHolder(viewHolder: ViewHolder, position: Int) {


        // Get element from your dataset at this position and replace the
        // contents of the view with that element
        var currentItem = workoutsDataSet[position]
        viewHolder.workout_txt.text = currentItem.workoutName

    }


    // Return the size of your dataset (invoked by the layout manager)
    override fun getItemCount() = workoutsDataSet.size

}

 */

import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.workoutbuilder.data.Workout
import com.example.workoutbuilder.data.WorkoutViewModel


class WorkoutsAdapter(private val onClick: (Workout) -> Unit, private val onDeleteClick: (Workout) -> Unit) : RecyclerView.Adapter<WorkoutsAdapter.MyViewHolder>() {
    private var workoutsList = emptyList<Workout>()

    class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val id_txt : TextView
        val workout_txt : TextView
        val deleteBtn : Button

        init {
            id_txt = itemView.findViewById(R.id.id_txt)
            workout_txt = itemView.findViewById(R.id.workout_txt)
            deleteBtn = itemView.findViewById(R.id.deleteWorkoutBtn)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return MyViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.text_row_item, parent, false))
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        var currentItem = workoutsList[position]
        holder.id_txt.text = currentItem.id.toString()
        holder.workout_txt.text = currentItem.workoutName

        holder.itemView.setOnClickListener {
            onClick(currentItem)
        }

        holder.deleteBtn.setOnClickListener {
            onDeleteClick(currentItem)
        }
    }

    override fun getItemCount(): Int {
        return workoutsList.size
    }

    fun setData(workouts: List<Workout>){
        this.workoutsList = workouts
        notifyDataSetChanged()
    }
}