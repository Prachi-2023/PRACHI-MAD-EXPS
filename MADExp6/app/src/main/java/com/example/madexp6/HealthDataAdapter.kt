package com.example.madexp6

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class HealthDataAdapter(private var healthDataList: List<HealthData>) :
    RecyclerView.Adapter<HealthDataAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvName)
        val tvDate: TextView = view.findViewById(R.id.tvDate)
        val tvBloodPressure: TextView = view.findViewById(R.id.tvBloodPressure)
        val tvSugarLevel: TextView = view.findViewById(R.id.tvSugarLevel)
        val tvWeight: TextView = view.findViewById(R.id.tvWeight)
        val tvSteps: TextView = view.findViewById(R.id.tvSteps)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_health_data, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = healthDataList[position]
        val context = holder.itemView.context
        
        holder.tvName.text = context.getString(R.string.name_format, data.name)
        holder.tvDate.text = context.getString(R.string.date_format, data.date)
        holder.tvBloodPressure.text = context.getString(R.string.bp_format, data.bloodPressure)
        holder.tvSugarLevel.text = context.getString(R.string.sugar_format, data.sugarLevel)
        holder.tvWeight.text = context.getString(R.string.weight_format, data.weight)
        holder.tvSteps.text = context.getString(R.string.steps_format, data.steps)
    }

    override fun getItemCount() = healthDataList.size

    @SuppressLint("NotifyDataSetChanged")
    fun updateData(newList: List<HealthData>) {
        healthDataList = newList
        notifyDataSetChanged()
    }
}