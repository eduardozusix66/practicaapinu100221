package com.example.simpleapicompose.data.remote
//NU100221 CARLOS EDUARDO NUNEZ UFG

import com.example.simpleapicompose.data.model.Post
import retrofit2.http.GET

interface ApiService {
    @GET("posts")
    suspend fun getPosts(): List<Post>
}