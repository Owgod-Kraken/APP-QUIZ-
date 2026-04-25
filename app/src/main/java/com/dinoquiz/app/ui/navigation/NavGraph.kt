package com.dinoquiz.app.ui.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.dinoquiz.app.ui.screens.QuizScreen
import com.dinoquiz.app.ui.screens.ResultScreen
import com.dinoquiz.app.ui.screens.WelcomeScreen
import com.dinoquiz.app.viewmodel.QuizViewModel

/** Rutas de navegación del quiz. */
object Routes {
    const val WELCOME = "welcome"
    const val QUIZ = "quiz"
    const val RESULT = "result"
}

/**
 * Grafo de navegación principal con transiciones animadas.
 */
@Composable
fun DinoQuizNavGraph(
    navController: NavHostController,
    viewModel: QuizViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    NavHost(
        navController = navController,
        startDestination = Routes.WELCOME,
        enterTransition = {
            slideIntoContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Start,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioLowBouncy,
                    stiffness = Spring.StiffnessLow
                )
            ) + fadeIn()
        },
        exitTransition = {
            slideOutOfContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Start
            ) + fadeOut()
        },
        popEnterTransition = {
            slideIntoContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.End,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioLowBouncy,
                    stiffness = Spring.StiffnessLow
                )
            ) + fadeIn()
        },
        popExitTransition = {
            slideOutOfContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.End
            ) + fadeOut()
        }
    ) {
        composable(Routes.WELCOME) {
            WelcomeScreen(
                onStartQuiz = {
                    viewModel.startQuiz()
                    navController.navigate(Routes.QUIZ) {
                        popUpTo(Routes.WELCOME) { inclusive = false }
                    }
                }
            )
        }

        composable(Routes.QUIZ) {
            LaunchedEffect(uiState.isQuizFinished) {
                if (uiState.isQuizFinished) {
                    navController.navigate(Routes.RESULT) {
                        popUpTo(Routes.QUIZ) { inclusive = true }
                    }
                }
            }
            if (!uiState.isQuizFinished) {
                QuizScreen(
                    state = uiState,
                    onAnswerSelected = { viewModel.selectAnswer(it) },
                    onNextQuestion = { viewModel.nextQuestion() }
                )
            }
        }

        composable(Routes.RESULT) {
            ResultScreen(
                score = uiState.score,
                totalQuestions = uiState.totalQuestions,
                resultMessage = viewModel.getResultMessage(),
                onRestartQuiz = {
                    viewModel.startQuiz()
                    navController.navigate(Routes.QUIZ) {
                        popUpTo(Routes.RESULT) { inclusive = true }
                    }
                },
                onGoHome = {
                    navController.navigate(Routes.WELCOME) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}
