package com.example.psikolog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.psikolog.ui.screens.ChatDetailScreen
import com.example.psikolog.ui.screens.ChatScreen
import com.example.psikolog.ui.screens.HomeScreen
import com.example.psikolog.ui.screens.ProfilSreen
import com.example.psikolog.ui.theme.TestTheme
import java.net.URLDecoder

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestTheme {
                val navController = rememberNavController()
                val snackbarHostState = remember { SnackbarHostState() }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
                ) {
                    AppNavigation(
                        navController = navController,
                        snackbarHostState = snackbarHostState,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}

@Composable
fun AppNavigation(
    navController: NavController,
    snackbarHostState: SnackbarHostState,
    modifier: Modifier = Modifier
) {
    val navHostController = navController as NavHostController

    val onNavigateToBottomBar: (Int) -> Unit = { index ->
        val route = when (index) {
            0 -> "home"
            1 -> "chat"
            2 -> "profil"
            else -> "home"
        }
        navHostController.navigate(route) {
            popUpTo(navHostController.graph.startDestinationId) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    NavHost(
        navController = navHostController,
        startDestination = "home",
        modifier = modifier
    ) {
        composable("home") {
            HomeScreen(onNavigateToBottomBar = onNavigateToBottomBar)
        }
        composable("chat") {
            ChatScreen(
                onNavigateToBottomBar = onNavigateToBottomBar,
                onNavigateToChatDetail = { nama, potoUrl ->
                    // Membawa data argumen ke layar detail
                    navHostController.navigate("chat_detail/$nama/$potoUrl")
                }
            )
        }
        composable(
            // Rute dinamis yang menerima parameter nama dan potoUrl
            route = "chat_detail/{nama}/{potoUrl}",
            arguments = listOf(
                navArgument("nama") { type = NavType.StringType },
                navArgument("potoUrl") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val nama = backStackEntry.arguments?.getString("nama") ?: "Psikolog"
            val potoUrlEncoded = backStackEntry.arguments?.getString("potoUrl") ?: ""
            // Decode URL kembali menjadi format normal
            val potoUrl = URLDecoder.decode(potoUrlEncoded, "UTF-8")

            ChatDetailScreen(
                psikologName = nama,
                psikologPoto = potoUrl,
                onNavigateBack = { navHostController.popBackStack() }
            )
        }
        composable("profil") {
            ProfilSreen(onNavigateToBottomBar = onNavigateToBottomBar)
        }
    }
}