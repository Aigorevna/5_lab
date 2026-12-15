package com.example.a5_lab

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun UserScreen(vm: UserViewModel = viewModel()) {
    val state by vm.state.collectAsState()

    when (val s = state) {
        is UiState.Loading -> Box(Modifier.fillMaxSize(), Alignment.Center) {
            CircularProgressIndicator()
        }
        is UiState.Error -> Column(
            Modifier.fillMaxSize(),
            Arrangement.Center,
            Alignment.CenterHorizontally
        ) {
            Text(s.message)
            Button(onClick = { vm.load() }) { Text("Повторить") }
        }
        is UiState.Success -> LazyColumn(Modifier.fillMaxSize()) {
            items(s.users) { u ->
                Column(Modifier.padding(16.dp)) {
                    Text(u.name, style = MaterialTheme.typography.titleMedium)
                    Text(u.email)
                    Text(u.phone)
                }
                HorizontalDivider()
            }
        }
    }
}