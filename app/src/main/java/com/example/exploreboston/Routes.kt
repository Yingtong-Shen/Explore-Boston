package com.example.exploreboston

sealed class Routes(val route: String) {
    object Home : Routes("home")

    object Categories : Routes("categories")

    object List : Routes("list/{category}") {
        fun createRoute(category: String) = "list/$category"
    }

    object Detail : Routes("detail/{category}/{id}") {
        fun createRoute(category: String, id: Int) = "detail/$category/$id"
    }


    object About : Routes("about")
    fun listRoute(category: String) = "list/$category"
    fun detailRoute(category: String, id: Int) = "detail/$category/$id"
}
