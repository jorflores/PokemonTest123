package com.example.pokemonnavigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.pokemonnavigation.model.getPokemons
import com.example.pokemonnavigation.navigation.ScreenNames
import com.example.pokemonnavigation.screens.DetailScreen
import com.example.pokemonnavigation.screens.HomeScreen
import com.example.pokemonnavigation.ui.theme.PokemonNavigationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PokemonNavigationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainNavigation(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MainNavigation(modifier: Modifier = Modifier) {

    val nav = rememberNavController()
    val pokemon = getPokemons()

    NavHost(navController = nav, startDestination = ScreenNames.Home.routes) {


        composable(ScreenNames.Home.routes) {
        HomeScreen(pokemons = pokemon, onItemClick = {
            nav.navigate(ScreenNames.Details.createRoute(it.id))
        })

        }

        composable (
            route = ScreenNames.Details.routes,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) {
             val id = it.arguments?.getInt("id") ?: 0
            val pokemon = pokemon.firstOrNull() {it.id == id}
            DetailScreen(pokemon)
        }

    }
}

