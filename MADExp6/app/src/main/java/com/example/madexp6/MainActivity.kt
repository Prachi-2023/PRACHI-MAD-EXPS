package com.example.madexp6

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var btnFetchData: ExtendedFloatingActionButton
    private lateinit var rvHealthData: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var tvEmptyState: TextView
    private lateinit var adapter: HealthDataAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnFetchData = findViewById(R.id.btnFetchData)
        rvHealthData = findViewById(R.id.rvHealthData)
        progressBar = findViewById(R.id.progressBar)
        tvEmptyState = findViewById(R.id.tvEmptyState)

        adapter = HealthDataAdapter(emptyList())
        rvHealthData.adapter = adapter

        btnFetchData.setOnClickListener {
            fetchHealthData()
        }
    }

    private fun fetchHealthData() {
        progressBar.visibility = View.VISIBLE
        tvEmptyState.visibility = View.GONE
        
        val call = RetrofitInstance.api.getHealthData()

        call.enqueue(object : Callback<List<HealthData>> {
            override fun onResponse(
                call: Call<List<HealthData>>,
                response: Response<List<HealthData>>
            ) {
                progressBar.visibility = View.GONE
                if (response.isSuccessful) {
                    val data = response.body() ?: emptyList()
                    if (data.isNotEmpty()) {
                        adapter.updateData(data)
                        tvEmptyState.visibility = View.GONE
                    } else {
                        tvEmptyState.text = getString(R.string.no_data_found)
                        tvEmptyState.visibility = View.VISIBLE
                    }
                } else {
                    val errorMsg = "Error: ${response.code()}"
                    tvEmptyState.text = errorMsg
                    tvEmptyState.visibility = View.VISIBLE
                }
            }

            override fun onFailure(call: Call<List<HealthData>>, t: Throwable) {
                progressBar.visibility = View.GONE
                val errorMsg = "Network Error: Please check internet or Beeceptor rule"
                tvEmptyState.text = errorMsg
                tvEmptyState.visibility = View.VISIBLE
                Toast.makeText(this@MainActivity, t.localizedMessage, Toast.LENGTH_LONG).show()
            }
        })
    }
}