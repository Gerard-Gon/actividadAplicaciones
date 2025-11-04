package com.example.pruebaapirest.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pruebaapirest.data.model.Post
import com.example.pruebaapirest.repository.PostRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class PostViewModel: ViewModel() {

    private val repository = PostRepository()

    private val _postList = MutableStateFlow<List<Post>>(emptyList())

    val postList: StateFlow<List<Post>> = _postList

    init {
        fetchPosts()
    }
    private fun fetchPosts(){
        viewModelScope.launch {
            try {
                _postList.value = repository.getPosts()
            }catch (e: Exception){
                println("Error al obtener datos: ${e.localizedMessage}")
            }
        }
    }
}