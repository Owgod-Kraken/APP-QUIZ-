package com.dinoquiz.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.dinoquiz.app.ui.navigation.DinoQuizNavGraph
import com.dinoquiz.app.ui.theme.DinoQuizTheme

/**
 * Activity principal de la aplicación DinoQuiz.
 * Configura el tema Material 3 y el grafo de navegación.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DinoQuizTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val navController = rememberNavController()
                    DinoQuizNavGraph(navController = navController)
                }
            }
        }
    }
}
