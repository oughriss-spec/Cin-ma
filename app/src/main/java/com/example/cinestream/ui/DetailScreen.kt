package com.example.cinestream.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.cinestream.data.Api

@Composable
fun DetailScreen(vm: HomeViewModel, id: Int, onBack: () -> Unit) {
    val movie = vm.cache[id]
    val context = LocalContext.current
    var trailerKey by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(id) {
        try {
            trailerKey = Api.service.videos(id).results
                .firstOrNull { it.site == "YouTube" && it.type == "Trailer" }?.key
        } catch (_: Exception) { }
    }

    if (movie == null) {
        Box(Modifier.fillMaxSize().background(Ink), Alignment.Center) {
            Text("Film introuvable")
        }
        return
    }

    Column(
        Modifier
            .fillMaxSize()
            .background(Ink)
            .verticalScroll(rememberScrollState())
    ) {
        Box(Modifier.fillMaxWidth().height(320.dp)) {
            AsyncImage(
                model = movie.backdropUrl,
                contentDescription = movie.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                Modifier
                    .fillMaxSize()
                    .background(Brush.verticalGradient(listOf(Color.Transparent, Ink)))
            )
            IconButton(onClick = onBack, modifier = Modifier.statusBarsPadding().padding(8.dp)) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Retour")
            }
        }

        Column(Modifier.padding(horizontal = 16.dp)) {
            Text(movie.title.orEmpty(), fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Text(
                listOfNotNull(
                    movie.year.ifBlank { null },
                    movie.vote_average?.let { "Note %.1f/10".format(it) }
                ).joinToString("   |   "),
                color = Mist,
                modifier = Modifier.padding(top = 4.dp)
            )
            Row(Modifier.padding(vertical = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    enabled = trailerKey != null,
                    onClick = {
                        val uri = Uri.parse("https://www.youtube.com/watch?v=$trailerKey")
                        context.startActivity(Intent(Intent.ACTION_VIEW, uri))
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Saffron, contentColor = Ink)
                ) { Text("Bande-annonce") }
                OutlinedButton(onClick = { vm.toggleList(movie.id) }) {
                    Text(if (movie.id in vm.myList) "Dans ma liste" else "+ Ma liste")
                }
            }
            Text(
                movie.overview?.ifBlank { null } ?: "Aucun synopsis disponible.",
                lineHeight = 22.sp,
                modifier = Modifier.padding(bottom = 32.dp)
            )
        }
    }
}
