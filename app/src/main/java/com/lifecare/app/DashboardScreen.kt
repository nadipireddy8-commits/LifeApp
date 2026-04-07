package com.lifecare.app

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.lifecare.app.ui.theme.GreenPrimary
import kotlinx.coroutines.delay

@Composable
fun DashboardScreen() {
    var animatedScore by remember { mutableFloatStateOf(0f) }
    val targetScore = 87f
    val history = listOf(
        "Walking +15",
        "Goal completed +20",
        "Healthy meal +10",
        "Social connection +12",
        "Meditation +8"
    )

    LaunchedEffect(Unit) {
        animateFloatAsState(
            targetValue = targetScore,
            animationSpec = tween(2000)
        ).value
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Score Progress Circle
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(
                modifier = Modifier
                    .size(200.dp)
                    .shadow(20.dp, CircleShape)
                    .clip(CircleShape)
            ) {
                val canvasWidth = size.minDimension
                val strokeWidth = 40f
                val radius = (canvasWidth - strokeWidth) / 2

                // Background circle
                drawCircle(
                    color = Color.LightGray,
                    radius = radius,
                    center = Offset(canvasWidth / 2, canvasWidth / 2),
                    style = Stroke(strokeWidth, cap = StrokeCap.Round)
                )

                // Progress arc
                val sweepAngle = (animatedScore / 100) * 360f
                drawArc(
                    color = GreenPrimary,
                    startAngle = -90f,
                    sweepAngle = sweepAngle,
                    useCenter = true,
                    topLeft = Offset(strokeWidth / 2, strokeWidth / 2),
                    size = size - Offset(strokeWidth, strokeWidth),
                    style = Stroke(strokeWidth, cap = StrokeCap.Round)
                )
            }

            // Score text
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.offset(y = (-20).dp)
            ) {
                Text(
                    text = "${animatedScore.toInt()}%",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = GreenPrimary
                )
                Text(
                    text = "This Week",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }
        }

        // History
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(bottom = 16.dp)
                ) {
                    Icon(Icons.Filled.History, contentDescription = null, tint = Color.Gray)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Recent Activity",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }

                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(history) { item ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(item)
                            Icon(
                                Icons.Filled.ArrowUpward,
                                contentDescription = null,
                                tint = GreenPrimary
                            )
                        }
                    }
                }
            }
        }
    }
}

