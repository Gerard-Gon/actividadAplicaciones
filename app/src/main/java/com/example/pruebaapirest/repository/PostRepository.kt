package com.example.pruebaapirest.repository
import com.example.pruebaapirest.data.model.Post
import com.example.pruebaapirest.data.remote.RetrofitInstance

class PostRepository {

    suspend fun getPosts(): List<Post>{
        return RetrofitInstance.api.getPosts()
    }
}