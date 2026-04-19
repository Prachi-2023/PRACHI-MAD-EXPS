package com.example.madexp10

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.madexp10.databinding.ElderlyItemBinding

class ElderlyAdapter(
    private val onItemClick: (ElderlyPerson) -> Unit,
    private val onDeleteClick: (ElderlyPerson) -> Unit
) : ListAdapter<ElderlyPerson, ElderlyAdapter.ElderlyViewHolder>(ElderlyDiffCallback()) {

    inner class ElderlyViewHolder(private val binding: ElderlyItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(elderly: ElderlyPerson) {
            val context = binding.root.context
            binding.tvName.text = elderly.name
            binding.tvAge.text = context.getString(R.string.age_format, elderly.age)
            binding.tvCondition.text = context.getString(R.string.condition_format, elderly.condition)
            
            binding.root.setOnClickListener {
                onItemClick(elderly)
            }
            
            binding.btnDelete.setOnClickListener {
                onDeleteClick(elderly)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ElderlyViewHolder {
        val binding = ElderlyItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ElderlyViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ElderlyViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ElderlyDiffCallback : DiffUtil.ItemCallback<ElderlyPerson>() {
        override fun areItemsTheSame(oldItem: ElderlyPerson, newItem: ElderlyPerson): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: ElderlyPerson, newItem: ElderlyPerson): Boolean {
            return oldItem == newItem
        }
    }
}