package com.example.githubusersearcher.data

import kotlinx.serialization.Serializable

@Serializable
data class SearchResults(
    val items: List<SearchResult>
)

@Serializable
data class SearchResult(
    val id: String,
    val login: String,
)
