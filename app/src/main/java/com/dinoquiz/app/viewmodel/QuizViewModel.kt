package com.dinoquiz.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dinoquiz.app.data.QuizRepository
import com.dinoquiz.app.data.model.AnswerState
import com.dinoquiz.app.data.model.QuizState
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel que gestiona el estado y la lógica del quiz de dinosaurios.
 * Implementa el patrón MVVM con StateFlow para el manejo reactivo del estado.
 */
class QuizViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(QuizState())
    val uiState: StateFlow<QuizState> = _uiState.asStateFlow()

    private var timerJob: Job? = null

    companion object {
        const val TIME_PER_QUESTION = 15
    }

    init {
        startQuiz()
    }

    /** Inicia o reinicia el quiz con preguntas mezcladas aleatoriamente. */
    fun startQuiz() {
        timerJob?.cancel()
        val questions = QuizRepository.getQuestions()
        _uiState.value = QuizState(
            questions = questions,
            isTimerRunning = true,
            timeRemaining = TIME_PER_QUESTION
        )
        startTimer()
    }

    /** Procesa la selección de una respuesta por parte del usuario. */
    fun selectAnswer(answerIndex: Int) {
        val currentState = _uiState.value
        if (currentState.answerState != AnswerState.UNANSWERED) return

        timerJob?.cancel()

        val isCorrect = answerIndex == currentState.currentQuestion?.correctAnswerIndex
        _uiState.update { state ->
            state.copy(
                selectedAnswerIndex = answerIndex,
                answerState = if (isCorrect) AnswerState.CORRECT else AnswerState.INCORRECT,
                score = if (isCorrect) state.score + 1 else state.score,
                isTimerRunning = false
            )
        }
    }

    /** Avanza a la siguiente pregunta o finaliza el quiz. */
    fun nextQuestion() {
        val currentState = _uiState.value
        val nextIndex = currentState.currentQuestionIndex + 1

        if (nextIndex >= currentState.totalQuestions) {
            _uiState.update { it.copy(isQuizFinished = true) }
        } else {
            _uiState.update { state ->
                state.copy(
                    currentQuestionIndex = nextIndex,
                    selectedAnswerIndex = null,
                    answerState = AnswerState.UNANSWERED,
                    timeRemaining = TIME_PER_QUESTION,
                    isTimerRunning = true
                )
            }
            startTimer()
        }
    }

    /** Inicia el temporizador para la pregunta actual. */
    private fun startTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (_uiState.value.timeRemaining > 0 && _uiState.value.isTimerRunning) {
                delay(1000L)
                _uiState.update { state ->
                    if (state.isTimerRunning) {
                        state.copy(timeRemaining = state.timeRemaining - 1)
                    } else {
                        state
                    }
                }
            }
            // Si el tiempo se agotó y no se ha respondido
            if (_uiState.value.answerState == AnswerState.UNANSWERED) {
                _uiState.update { state ->
                    state.copy(
                        answerState = AnswerState.INCORRECT,
                        isTimerRunning = false
                    )
                }
            }
        }
    }

    /** Obtiene un mensaje según el porcentaje de aciertos. */
    fun getResultMessage(): String {
        val percentage = _uiState.value.scorePercentage
        return when {
            percentage >= 90f -> "🏆 ¡Eres un paleontólogo experto!"
            percentage >= 70f -> "🦖 ¡Excelente! Sabes mucho sobre dinosaurios"
            percentage >= 50f -> "🦕 ¡Buen trabajo! Vas por buen camino"
            percentage >= 30f -> "📚 Necesitas estudiar un poco más"
            else -> "🥚 ¡No te preocupes! Intenta de nuevo"
        }
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}
