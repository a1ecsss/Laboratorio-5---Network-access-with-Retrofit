package com.uvg.lab6pokemon.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Divider
import androidx.compose.material.LinearProgressIndicator
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PokemonListScreen(
    viewModel: MainViewModel,
    onClick: (String) -> Unit
) {
    val list = viewModel.list.collectAsState().value
    val loading = viewModel.loading.collectAsState().value
    val error = viewModel.error.collectAsState().value

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("MainFragment", style = MaterialTheme.typography.h6)
        if (loading) {
            Spacer(Modifier.height(8.dp))
            LinearProgressIndicator(Modifier.fillMaxWidth())
        }
        error?.let {
            Spacer(Modifier.height(8.dp))
            Text("Error: $it", color = androidx.compose.ui.graphics.Color.Red)
        }
        Spacer(Modifier.height(8.dp))
        LazyColumn {
            items(list) { p ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .clickable { onClick(p.name) }
                        .padding(vertical = 12.dp)
                ) {
                    Text(p.name.replaceFirstChar { it.uppercase() })
                }
                Divider()
            }
        }
    }
}
