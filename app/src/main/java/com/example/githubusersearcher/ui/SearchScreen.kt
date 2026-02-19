package com.example.githubusersearcher.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.githubusersearcher.data.SearchResult
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SearchScreen(
    viewModel: SearchViewModel = koinViewModel()
) {
    val input by viewModel.inputState.collectAsStateWithLifecycle()
    val users by viewModel.userName.collectAsStateWithLifecycle()

    Content(
        input = input,
        users = users,
        onInputChange = { viewModel.inputState.value = it }
    )
}

@Composable
fun Content(
    input: String,
    users: List<SearchResult>,
    onInputChange: (String) -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        TextField(
            value = input,
            onValueChange = {
                onInputChange(it)
            },
        )
        LazyColumn {
            items(users) {
                UserText(it.login)
            }
        }
    }

}

@Composable
fun UserText(
    text: String,
    modifier: Modifier = Modifier,
) {
    Text(text, modifier = modifier)
}

