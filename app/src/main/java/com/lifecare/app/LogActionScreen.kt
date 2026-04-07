package com.lifecare.app

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.lifecare.app.ui.theme.GreenPrimary

@Composable
fun LogActionScreen() {
    var selectedActivity by remember { mutableStateOf("") }
    var emotion by remember { mutableStateOf("") }
    val activities = listOf("Walking", "Running", "Reading", "Meditation", "Work", "Social Media", "Healthy Meal")
    val emotions = listOf("Happy 😊", "Sad 😢", "Motivated 💪", "Tired 😴", "Stressed 😰")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Log Your Activity",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // Activity Selection
        OutlinedTextField(
            value = selectedActivity,
            onValueChange = { },
            label = { Text("Activity") },
            leadingIcon = { Icon(Icons.Filled.Add, contentDescription = null) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(activities) { activity ->
                FilterChip(
                    selected = selectedActivity == activity,
                    onClick = { selectedActivity = activity },
                    label = { Text(activity) },
                    leadingIcon = { Icon(Icons.Filled.CheckCircle, contentDescription = null) },
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Emotion Selection
        Text(
            text = "How do you feel?",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn {
            items(emotions) { emo ->
                AssistChip(
                    onClick = { emotion = emo },
                    label = { Text(emo) },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = if (emotion == emo) GreenPrimary else Color.Transparent
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { /* Log action */ },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .shadow(8.dp, RoundedCornerShape(16.dp)),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
        ) {
            Text("Log Action", fontSize = MaterialTheme.typography.titleLarge.fontSize)
        }
    }
}

