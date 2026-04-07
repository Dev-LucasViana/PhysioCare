//package com.physiocare.app
//
//import android.os.Bundle
//import androidx.activity.ComponentActivity
//import androidx.activity.compose.setContent
//import com.physiocare.app.ui.theme.login.LoginScreen
//
//class MainActivity : ComponentActivity() {
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//
//        setContent {
//            LoginScreen()
//        }
//    }
//}
package com.physiocare.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.physiocare.app.ui.theme.login.LoginScreen
import com.physiocare.app.ui.theme.agendamento.AgendamentoScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            var telaAtual by remember { mutableStateOf("login") }

            when (telaAtual) {
                "login" -> LoginScreen(
                    onLoginSuccess = {
                        telaAtual = "agendamento"
                    }
                )

                "agendamento" -> AgendamentoScreen()
            }
        }
    }
}