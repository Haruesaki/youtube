package com.example.utpmobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.utpmobile.model.youtube
import com.example.utpmobile.model.youtubeSource
import com.example.utpmobile.ui.theme.UTPMobileTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UTPMobileTheme {
                MainAppScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppScreen() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // menyimpan riwayat video
    val historyList = remember { mutableStateListOf<youtube>() }

    Scaffold(
        bottomBar = {
            if (currentRoute == null || !currentRoute.startsWith("detail")) {
                NavigationBar {
                    NavigationBarItem(
                        icon = { Icon(Icons.Filled.Home, contentDescription = "Beranda") },
                        label = { Text("Beranda") },
                        selected = currentRoute == "home",
                        onClick = {
                            navController.navigate("home") {
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Filled.List, contentDescription = "Koleksi") },
                        label = { Text("Koleksi") },
                        selected = currentRoute == "collection",
                        onClick = {
                            navController.navigate("collection") {
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("home") {
                HomeScreen(
                    onVideoClick = { videoIndex ->
                        val clickedVideo = youtubeSource.video[videoIndex]
                        historyList.remove(clickedVideo)
                        historyList.add(0, clickedVideo)

                        navController.navigate("detail/$videoIndex")
                    }
                )
            }
            composable("collection") {
                CollectionScreen(
                    historyList = historyList,
                    onVideoClick = { videoIndex ->
                        navController.navigate("detail/$videoIndex")
                    }
                )
            }
            composable(
                route = "detail/{videoIndex}",
                arguments = listOf(navArgument("videoIndex") { type = NavType.IntType })
            ) { backStackEntry ->
                val index = backStackEntry.arguments?.getInt("videoIndex") ?: 0
                DetailScreen(
                    videoIndex = index,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }
    }
}