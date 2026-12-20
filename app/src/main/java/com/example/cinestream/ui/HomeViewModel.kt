package com.example.cinestream.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cinestream.BuildConfig
import com.example.cinestream.data.Api
import com.example.cinestream.data.Movie
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {
    var rows by mutableStateOf<List<Pair<String, List<Movie>>>>(emptyList())
        private set
    var loading by mutableStateOf(true)
        private set
    var error by mutableStateOf<String?>(null)
        private set
    var query by mutableStateOf("")
        private set
    var results by mutableStateOf<List<Movie>>(emptyList())
        private set

    /** Films déjà chargés, retrouvés par id pour l'écran de détails. */
    val cache = mutableMapOf<Int, Movie>()

    /** "Ma liste" (en mémoire uniquement). */
    val myList = mutableStateListOf<Int>()

    private var searchJob: Job? = null

    init { load() }

    fun load() {
        if (BuildConfig.TMDB_API_KEY.isBlank()) {
            loading = false
            error = "Clé TMDB manquante : ajoutez TMDB_API_KEY dans local.properties."
            return
        }
        viewModelScope.launch {
            loading = true
            error = null
            try {
                val trending = async { Api.service.trending() }
                val popular = async { Api.service.popular() }
                val top = async { Api.service.topRated() }
                val upcoming = async { Api.service.upcoming() }
                val list = listOf(
                    "Tendances de la semaine" to trending.await().results,
                    "Populaires" to popular.await().results,
                    "Les mieux notés" to top.await().results,
                    "Prochainement" to upcoming.await().results
                )
                list.forEach { (_, movies) -> movies.forEach { cache[it.id] = it } }
                rows = list
            } catch (e: Exception) {
                error = "Impossible de charger les films. Vérifiez la connexion et la clé API."
            }
            loading = false
        }
    }

    fun onQuery(q: String) {
        query = q
        searchJob?.cancel()
        if (q.trim().length < 2) {
            results = emptyList()
            return
        }
        searchJob = viewModelScope.launch {
            delay(400)
            try {
                val found = Api.service.search(q.trim()).results
                found.forEach { cache[it.id] = it }
                results = found
            } catch (_: Exception) {
                results = emptyList()
            }
        }
    }

    fun toggleList(id: Int) {
        if (!myList.remove(id)) myList.add(id)
    }
}
