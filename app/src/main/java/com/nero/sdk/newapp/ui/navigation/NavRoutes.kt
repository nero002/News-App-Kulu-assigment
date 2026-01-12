package com.nero.sdk.newapp.ui.navigation

import android.net.Uri
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.Article
import androidx.compose.material.icons.outlined.Home
import androidx.compose.ui.graphics.vector.ImageVector

sealed class NavRoutes(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    data object Feed : NavRoutes("feed", "Feed", Icons.Outlined.Home)
    data object Bookmarks : NavRoutes("bookmarks", "Bookmarks", Icons.Outlined.Bookmarks)

    data object Detail : NavRoutes("detail?url={url}", "Detail", Icons.Outlined.Article) {
        fun createRoute(url: String): String = "detail?url=${Uri.encode(url)}"
    }
}
