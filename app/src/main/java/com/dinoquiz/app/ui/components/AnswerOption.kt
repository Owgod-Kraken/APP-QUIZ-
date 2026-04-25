package com.dinoquiz.app.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dinoquiz.app.data.model.AnswerState
import com.dinoquiz.app.ui.theme.CorrectGreen
import com.dinoquiz.app.ui.theme.CorrectGreenBg
import com.dinoquiz.app.ui.theme.IncorrectRed
import com.dinoquiz.app.ui.theme.IncorrectRedBg

/**
 * Componente de opción de respuesta con animaciones de feedback visual.
 */
@Composable
fun AnswerOption(
    text: String,
    index: Int,
    isSelected: Boolean,
    isCorrectAnswer: Boolean,
    answerState: AnswerState,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isAnswered = answerState != AnswerState.UNANSWERED

    val backgroundColor by animateColorAsState(
        targetValue = when {
            !isAnswered -> MaterialTheme.colorScheme.surface
            isCorrectAnswer -> CorrectGreenBg
            isSelected -> IncorrectRedBg
            else -> MaterialTheme.colorScheme.surface
        },
        animationSpec = tween(durationMillis = 400),
        label = "bg_color"
    )

    val borderColor by animateColorAsState(
        targetValue = when {
            !isAnswered && isSelected -> MaterialTheme.colorScheme.primary
            !isAnswered -> MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
            isCorrectAnswer -> CorrectGreen
            isSelected -> IncorrectRed
            else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.1f)
        },
        animationSpec = tween(durationMillis = 400),
        label = "border_color"
    )

    val scale by animateFloatAsState(
        targetValue = when {
            isAnswered && isCorrectAnswer -> 1.02f
            isAnswered && isSelected && !isCorrectAnswer -> 0.98f
            else -> 1f
        },
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "scale"
    )

    val optionLabel = ('A' + index).toString()

    Surface(
        onClick = { if (!isAnswered) onClick() },
        modifier = modifier
            .fillMaxWidth()
            .scale(scale),
        shape = RoundedCornerShape(16.dp),
        color = backgroundColor,
        border = BorderStroke(
            width = if (isAnswered && (isCorrectAnswer || isSelected)) 2.dp else 1.dp,
            color = borderColor
        ),
        tonalElevation = if (!isAnswered) 1.dp else 0.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Indicador de opción
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = when {
                    isAnswered && isCorrectAnswer -> CorrectGreen
                    isAnswered && isSelected -> IncorrectRed
                    else -> MaterialTheme.colorScheme.primaryContainer
                },
                modifier = Modifier.size(32.dp)
            ) {
                Row(
                    modifier = Modifier.padding(4.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = optionLabel,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = when {
                            isAnswered && (isCorrectAnswer || isSelected) -> Color.White
                            else -> MaterialTheme.colorScheme.onPrimaryContainer
                        }
                    )
                }
            }

            // Texto de la opción
            Text(
                text = text,
                style = MaterialTheme.typography.bodyLarge,
                color = when {
                    isAnswered && isCorrectAnswer -> CorrectGreen
                    isAnswered && isSelected -> IncorrectRed
                    else -> MaterialTheme.colorScheme.onSurface
                },
                fontWeight = if (isAnswered && isCorrectAnswer) FontWeight.Bold else FontWeight.Normal,
                modifier = Modifier.weight(1f)
            )

            // Icono de estado
            if (isAnswered) {
                Icon(
                    imageVector = when {
                        isCorrectAnswer -> Icons.Filled.CheckCircle
                        isSelected -> Icons.Filled.Cancel
                        else -> Icons.Filled.RadioButtonUnchecked
                    },
                    contentDescription = when {
                        isCorrectAnswer -> "Respuesta correcta"
                        isSelected -> "Respuesta incorrecta"
                        else -> null
                    },
                    tint = when {
                        isCorrectAnswer -> CorrectGreen
                        isSelected -> IncorrectRed
                        else -> Color.Transparent
                    },
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}
