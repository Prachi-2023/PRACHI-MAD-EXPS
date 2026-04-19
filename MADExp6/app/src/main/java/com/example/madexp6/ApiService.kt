package com.example.madexp6

import retrofit2.Call
import retrofit2.http.GET

interface ApiService {
    @GET("/")
    fun getHealthData(): Call<List<HealthData>>
}