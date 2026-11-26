package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.QuizQuestion
import com.example.ui.theme.CharcoalBlack
import com.example.ui.theme.DangerRed
import com.example.ui.theme.LimeAccentSoft
import com.example.ui.theme.SafetyGreen

@Composable
fun TrustLabScreen(
    questions: List<QuizQuestion>,
    currentIndex: Int,
    score: Int,
    selectedOption: Int?,
    isAnswered: Boolean,
    onAnswer: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onRestart: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    if (questions.isEmpty()) return
    val currentQuestion = questions.getOrNull(currentIndex)
    val listState = rememberLazyListState()
    val progress by animateFloatAsState(
        targetValue = (currentIndex + if (isAnswered) 1 else 0).toFloat() / questions.size,
        label = "quizProgress"
    )
    LaunchedEffect(currentIndex) { listState.scrollToItem(0) }
    LaunchedEffect(isAnswered) {
        if (isAnswered && currentQuestion != null) listState.animateScrollToItem(currentQuestion.options.size + 2)
    }

    LazyColumn(
        state = listState,
        modifier = modifier
            .fillMaxSize()
            .testTag("trust_lab_screen"),
        contentPadding = PaddingValues(horizontal = 22.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        if (currentQuestion == null) {
            item {
                Card(Modifier.fillMaxWidth()) {
                    Column(
                        Modifier.padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("Hoàn thành TrustLab", style = MaterialTheme.typography.headlineSmall)
                        Text("Bạn trả lời đúng ${score / 100}/${questions.size} câu.")
                        Text("Tổng điểm: $score/${questions.size * 100}")
                        Button(onClick = onRestart) { Text("Làm lại") }
                    }
                }
            }
        } else {
            // 1. Progress & Score Pill Card
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(3.dp, RoundedCornerShape(24.dp)),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(LimeAccentSoft),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.School,
                                    contentDescription = null,
                                    tint = CharcoalBlack,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = "Câu ${currentIndex + 1}/${questions.size}",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        Surface(
                            color = LimeAccentSoft,
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.EmojiEvents,
                                    contentDescription = null,
                                    tint = CharcoalBlack,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "$score điểm",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = CharcoalBlack
                                )
                            }
                        }
                    }
                    LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth())
                }
            }

            // 2. Question Situation Card
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(3.dp, RoundedCornerShape(26.dp)),
                    shape = RoundedCornerShape(26.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = currentQuestion.title,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = currentQuestion.situationText,
                            fontSize = 13.sp,
                            lineHeight = 19.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // 3. Options List
            items(currentQuestion.options.size) { index ->
                val optionText = currentQuestion.options[index]
                val isSelected = selectedOption == index
                val isCorrect = index == currentQuestion.correctIndex

                val cardBg by animateColorAsState(when {
                    isAnswered && isCorrect -> Color(0xFFEAF9EE)
                    isAnswered && isSelected && !isCorrect -> Color(0xFFFEE2E2)
                    isSelected -> LimeAccentSoft
                    else -> MaterialTheme.colorScheme.surface
                }, label = "quizOptionColor")

                val borderColor = when {
                    isAnswered && isCorrect -> SafetyGreen
                    isAnswered && isSelected && !isCorrect -> DangerRed
                    isSelected -> CharcoalBlack
                    else -> Color.Transparent
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(1.dp, RoundedCornerShape(20.dp))
                        .clickable(enabled = !isAnswered) { onAnswer(index) }
                        .testTag("quiz_option_$index"),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = cardBg),
                    border = androidx.compose.foundation.BorderStroke(1.5.dp, borderColor)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(
                                    if (isSelected) CharcoalBlack else MaterialTheme.colorScheme.surfaceVariant
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = ('A' + index).toString(),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface
                            )
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Text(
                            text = optionText,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            lineHeight = 18.sp,
                            color = if (isAnswered && (isCorrect || isSelected)) CharcoalBlack else MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // 4. Explanation and Next Button when answered
            if (isAnswered) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(2.dp, RoundedCornerShape(22.dp)),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (selectedOption == currentQuestion.correctIndex) Color(0xFFEAF9EE) else Color(0xFFFEE2E2)
                        )
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Text(
                                text = if (selectedOption == currentQuestion.correctIndex) "Chính xác! +100 điểm" else "Chưa chính xác!",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (selectedOption == currentQuestion.correctIndex) SafetyGreen else DangerRed
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = currentQuestion.explanation,
                                fontSize = 12.sp,
                                lineHeight = 17.sp,
                                color = CharcoalBlack
                            )
                        }
                    }
                }

                item {
                    Button(
                        onClick = onNextQuestion,
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("quiz_next_button")
                    ) {
                        Text(if (currentIndex == questions.lastIndex) "Xem kết quả" else "Câu tiếp theo", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

        }

        item {
            Spacer(modifier = Modifier.height(70.dp))
        }
    }
}
