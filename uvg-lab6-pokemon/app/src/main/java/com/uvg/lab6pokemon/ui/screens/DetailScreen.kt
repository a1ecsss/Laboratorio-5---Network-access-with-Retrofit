package com.uvg.lab6pokemon.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.uvg.lab6pokemon.data.remote.PokemonDetail

@Composable
fun DetailScreen(name: String, viewModel: DetailViewModel, onBack: () -> Unit) {
    val detail = viewModel.detail.collectAsState().value
    LaunchedEffect(name) { viewModel.load(name) }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = "back") }
            Text("DetailFragment", style = MaterialTheme.typography.h6)
        }
        Spacer(Modifier.height(12.dp))
        Text(name.replaceFirstChar { it.uppercase() }, style = MaterialTheme.typography.subtitle1)
        Spacer(Modifier.height(16.dp))
        detail?.let { DetailSprites(it) }
    }
}

@Composable
private fun DetailSprites(detail: PokemonDetail) {
    val s = detail.sprites
    SpriteRow("Front", s.front_default)
    SpriteRow("Back", s.back_default)
    SpriteRow("Front Shiny", s.front_shiny)
    SpriteRow("Back Shiny", s.back_shiny)
}

@Composable
private fun SpriteRow(title: String, url: String?) {
    if (url == null) return
    Row(
        Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, modifier = Modifier.width(120.dp))
        AsyncImage(model = url, contentDescription = title, modifier = Modifier.size(96.dp))
    }
}
