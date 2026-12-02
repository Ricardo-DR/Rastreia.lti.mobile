package br.dev.rastreialti.app

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import br.dev.rastreialti.app.views.CargaScreen
import br.dev.rastreialti.app.views.HomeScreen
import br.dev.rastreialti.app.views.LoginScreen
import br.dev.rastreialti.app.views.SolicitarCargaScreen

@Composable
fun AppNavigation(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ){
        composable("login"){
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate("home"){
                        popUpTo("login"){ inclusive = true}
                    }
                }
            )
        }
        composable("home"){
            HomeScreen(
                onNavigateToSolicitarCarga = {
                    navController.navigate("solicitar") {
                        launchSingleTop = true
                    }
                },
                onCargaClick = { id ->
                    navController.navigate("carga/$id")
                },
                onLogout = {
                    navController.navigate("login"){
                        popUpTo(0){ inclusive = true}
                    }
                }
            )
        }
        composable("solicitar") {
            SolicitarCargaScreen(
                onNavigateToDashboard = { navController.popBackStack() },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
        composable(
            route = "carga/{id}",
            arguments = listOf(navArgument("id") { type = NavType.LongType })
        ) { backStackEntry ->
            val cargaId = backStackEntry.arguments?.getLong("id") ?: 0L
            CargaScreen(
                cargaId = cargaId,
                onVoltar = { navController.popBackStack() }
            )
        }

    }
}