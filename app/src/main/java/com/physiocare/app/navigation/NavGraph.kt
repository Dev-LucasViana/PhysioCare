package com.physiocare.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.physiocare.app.ui.theme.login.LoginScreen
import com.physiocare.app.ui.theme.agendamento.AgendamentoScreen

//@Composable
//fun NavGraph() {
//    val navController = rememberNavController()
//
//    NavHost(
//        navController = navController,
//        startDestination = "login"
//    ) {
//
//        composable("login") {
//            LoginScreen(
//                onLoginClick = {
//                    navController.navigate("agendamento")
//                }
//            )
//        }
//
//        composable("agendamento") {
//            AgendamentoScreen()
//        }
//    }
//}