package com.example.cinestream.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.cinestream.data.Movie

@Composable
fun HomeScreen(vm: HomeViewModel, onOpen: (Movie) -> Unit) {
    Column(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
    ) {
        Text(
            "CinéStream",
            color = Saffron,
            fontSize = 26.sp,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier.padding(start = 16.dp, top = 12.dp, end = 16.dp)
        )
        OutlinedTextField(
            value = vm.query,
            onValueChange = vm::onQuery,
            placeholder = { Text("Rechercher un film") },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
        )

        when {
            vm.loading -> Box(Modifier.fillMaxSize(), Alignment.Center) {
                CircularProgressIndicator(color = Saffron)
            }

            vm.error != null -> Column(
                Modifier.fillMaxSize().padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(vm.error!!, color = Mist)
                Button(onClick = vm::load, modifier = Modifier.padding(top = 16.dp)) {
                    Text("Réessayer")
                }
            }

            vm.query.trim().length >= 2 -> LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                contentPadding = PaddingValues(12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(vm.results, key = { it.id }) { m ->
                    Poster(m, Modifier.fillMaxWidth()) { onOpen(m) }
                }
            }

            else -> LazyColumn(contentPadding = PaddingValues(bottom = 24.dp)) {
                vm.rows.firstOrNull()?.second?.firstOrNull()?.let { hero ->
                    item { Hero(hero, vm, onOpen) }
                }
                items(vm.rows) { (title, movies) ->
                    Text(
                        title,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(start = 16.dp, top = 20.dp, bottom = 8.dp)
                    )
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(movies, key = { it.id }) { m ->
                            Poster(m, Modifier.width(120.dp)) { onOpen(m) }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun Hero(movie: Movie, vm: HomeViewModel, onOpen: (Movie) -> Unit) {
    Box(
        Modifier
            .fillMaxWidth()
            .height(420.dp)
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .clip(RoundedCornerShape(16.dp))
    ) {
        AsyncImage(
            model = movie.posterUrl ?: movie.backdropUrl,
            contentDescription = movie.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(Color.Transparent, Ink.copy(alpha = 0.95f))))
        )
        Column(Modifier.align(Alignment.BottomStart).padding(16.dp)) {
            Text(
                movie.title.orEmpty(),
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Row(Modifier.padding(top = 12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = { onOpen(movie) },
                    colors = ButtonDefaults.buttonColors(containerColor = Saffron, contentColor = Ink)
                ) { Text("Voir la fiche") }
                OutlinedButton(onClick = { vm.toggleList(movie.id) }) {
                    Text(if (movie.id in vm.myList) "Dans ma liste" else "+ Ma liste")
                }
            }
        }
    }
}

@Composable
fun Poster(movie: Movie, modifier: Modifier = Modifier, onClick: () -> Unit) {
    AsyncImage(
        model = movie.posterUrl,
        contentDescription = movie.title,
        contentScale = ContentScale.Crop,
        modifier = modifier
            .aspectRatio(2f / 3f)
            .clip(RoundedCornerShape(8.dp))
            .background(Plum)
            .clickable(onClick = onClick)
    )
}
