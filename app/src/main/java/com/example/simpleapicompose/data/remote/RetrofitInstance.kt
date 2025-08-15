package com.example.simpleapicompose.data.remote

import com.squareup.moshi.Moshi
import com.squareup.moshi.Moshi.*
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
//NU100221 CARLOS EDUARDO NUNEZ UFG
object RetrofitInstance {
    private val moshi = Builder()
        .add(KotlinJsonAdapterFactory())
        .build()
    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(ApiService::class.java)
    }
    }