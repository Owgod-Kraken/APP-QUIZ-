package com.dinoquiz.app.data.model

/**
 * Representa una pregunta del quiz con sus opciones de respuesta.
 *
 * @param id Identificador único de la pregunta
 * @param text Texto de la pregunta
 * @param options Lista de opciones de respuesta (mínimo 4)
 * @param correctAnswerIndex Índice de la respuesta correcta en la lista de opciones
 * @param explanation Explicación breve de la respuesta correcta
 * @param imageEmoji Emoji representativo del dinosaurio (decoración visual)
 */
data class Question(
    val id: Int,
    val text: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val explanation: String,
    val imageEmoji: String = "🦕"
)

/**
 * Estado de la respuesta seleccionada por el usuario.
 */
enum class AnswerState {
    UNANSWERED,
    CORRECT,
    INCORRECT
}

/**
 * Estado general del quiz.
 */
data class QuizState(
    val questions: List<Question> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val score: Int = 0,
    val selectedAnswerIndex: Int? = null,
    val answerState: AnswerState = AnswerState.UNANSWERED,
    val isQuizFinished: Boolean = false,
    val timeRemaining: Int = 15,
    val isTimerRunning: Boolean = false
) {
    val currentQuestion: Question?
        get() = questions.getOrNull(currentQuestionIndex)

    val progress: Float
        get() = if (questions.isEmpty()) 0f
                else (currentQuestionIndex.toFloat() / questions.size.toFloat())

    val totalQuestions: Int
        get() = questions.size

    val scorePercentage: Float
        get() = if (totalQuestions == 0) 0f else (score.toFloat() / totalQuestions.toFloat()) * 100f
}
