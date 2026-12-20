package com.example.assignmentq4

import retrofit2.http.GET

interface ApiService {

    // https://jsonplaceholder.typicode.com/users/1
    @GET("users/1")
    suspend fun getUser(): User
}
