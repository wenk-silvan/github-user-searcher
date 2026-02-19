package com.example.githubusersearcher.data

import retrofit2.http.GET
import retrofit2.http.Query

interface GitHubService {
    @GET("search/users")
    suspend fun searchUsers(@Query("q") userName: String): SearchResults
}