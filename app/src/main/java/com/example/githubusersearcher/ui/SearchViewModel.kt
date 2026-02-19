package com.example.githubusersearcher.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.githubusersearcher.data.GitHubService
import com.example.githubusersearcher.data.SearchResult
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@OptIn(FlowPreview::class)
class SearchViewModel(
    private val service: GitHubService
) : ViewModel() {

    val inputState = MutableStateFlow("")

    init {
        viewModelScope.launch {
            inputState
                .debounce { 1000L }
                .collectLatest {
                    if (it.isBlank()) {
                        _userNames.value = emptyList()
                    } else {
                        searchUsers(it)
                    }
                }
        }
    }

    private val _userNames = MutableStateFlow(emptyList<SearchResult>())
    val userName = _userNames.asStateFlow()

    suspend fun searchUsers(name: String) {
        try {
            Log.i(SearchViewModel::class.java.simpleName, "Searching for: $name")
            val result = service.searchUsers(name)
            _userNames.update { result.items }
        } catch (e: Exception) {
            if (e is CancellationException) throw e
            Log.e(SearchViewModel::class.java.simpleName, "Error while searching users: $e")
        }
    }
}
