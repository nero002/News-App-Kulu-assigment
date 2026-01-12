package com.nero.sdk.newapp.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink
import com.nero.sdk.newapp.ui.model.ArticleUi
import com.nero.sdk.newapp.ui.screens.bookmarks.BookmarksRoute
import com.nero.sdk.newapp.ui.screens.detail.DetailRoute
import com.nero.sdk.newapp.ui.screens.feed.FeedRoute

@Composable
fun NewsAppRoot() {
    val navController = rememberNavController()
    val bottomDestinations = listOf(NavRoutes.Feed, NavRoutes.Bookmarks)
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val showBottomBar = bottomDestinations.any { it.route == currentRoute }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    bottomDestinations.forEach { destination ->
                        val selected = currentRoute == destination.route
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                if (!selected) {
                                    navController.navigate(destination.route) {
                                        popUpTo(NavRoutes.Feed.route) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            },
                            icon = {
                                androidx.compose.material3.Icon(
                                    imageVector = destination.icon,
                                    contentDescription = null
                                )
                            },
                            label = { Text(destination.label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = NavRoutes.Feed.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = NavRoutes.Feed.route) {
                FeedRoute(
                    onOpenArticle = { article ->
                        navController.currentBackStackEntry?.savedStateHandle?.set(
                            "article",
                            article
                        )
                        navController.navigate(NavRoutes.Detail.createRoute(article.url))
                    }
                )
            }
            composable(route = NavRoutes.Bookmarks.route) {
                BookmarksRoute(
                    onOpenArticle = { article ->
                        navController.currentBackStackEntry?.savedStateHandle?.set(
                            "article",
                            article
                        )
                        navController.navigate(NavRoutes.Detail.createRoute(article.url))
                    }
                )
            }
            composable(
                route = NavRoutes.Detail.route,
                arguments = listOf(
                    navArgument(DetailArgs.URL) {
                        type = NavType.StringType
                        defaultValue = ""
                    }
                ),
                deepLinks = listOf(navDeepLink { uriPattern = "newsapp://article?url={url}" })
            ) { backStackEntry ->
                val url = backStackEntry.arguments?.getString(DetailArgs.URL).orEmpty()
                val article = navController.previousBackStackEntry
                    ?.savedStateHandle
                    ?.get<ArticleUi>("article")
                DetailRoute(
                    url = url,
                    articleFromNav = article,
                    onNavigateUp = { navController.popBackStack() }
                )
            }
        }
    }
}

private object DetailArgs {
    const val URL = "url"
}
