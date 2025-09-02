package com.example.pokemonnavigation.navigation

sealed class ScreenNames(val routes: String){
    object Home: ScreenNames("homes")
    object Details: ScreenNames("details/{id}") {
        fun createRoute(id: Int) = "details/$id"
    }

}