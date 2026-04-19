package com.example.madexp10

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.madexp10.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {
    private val viewModel: ElderlyViewModel by viewModels()
    private lateinit var adapter: ElderlyAdapter
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupAddButton()
        
        viewModel.allElderly.observe(this) { list ->
            adapter.submitList(list)
        }
    }

    private fun setupRecyclerView() {
        adapter = ElderlyAdapter(
            onItemClick = { elderly ->
                // Show details or edit
                Snackbar.make(binding.root, "Notes: ${elderly.notes}", Snackbar.LENGTH_LONG).show()
            },
            onDeleteClick = { elderly ->
                viewModel.delete(elderly)
                Toast.makeText(this, "${elderly.name} removed", Toast.LENGTH_SHORT).show()
            }
        )
        binding.rvElderly.layoutManager = LinearLayoutManager(this)
        binding.rvElderly.adapter = adapter
    }

    private fun setupAddButton() {
        binding.btnAdd.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            val ageString = binding.etAge.text.toString().trim()
            val age = ageString.toIntOrNull() ?: 0
            val condition = binding.etCondition.text.toString().trim()
            val medication = binding.etMedication.text.toString().trim()
            val notes = binding.etNotes.text.toString().trim()

            if (name.isNotEmpty()) {
                val elderly = ElderlyPerson(
                    name = name,
                    age = age,
                    condition = condition,
                    medication = medication,
                    notes = notes
                )
                viewModel.insert(elderly)
                clearInputs()
                Toast.makeText(this, "Record Added Successfully", Toast.LENGTH_SHORT).show()
            } else {
                binding.etName.error = "Name is required"
            }
        }
    }

    private fun clearInputs() {
        binding.etName.text?.clear()
        binding.etAge.text?.clear()
        binding.etCondition.text?.clear()
        binding.etMedication.text?.clear()
        binding.etNotes.text?.clear()
        binding.etName.requestFocus()
    }
}