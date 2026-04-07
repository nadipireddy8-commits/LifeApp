package com.lifecare.app

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Alarm
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.lifecare.app.ui.theme.GreenPrimary
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun GoalsScreen() {
    var newGoal by remember { mutableStateOf("") }
    var reminder by remember { mutableStateOf(false) }
    val goals = listOf(
        Goal("Walk 10k steps daily", "2024-12-31", true),
        Goal("Read 30min/day", "Ongoing", true),
        Goal("Meditation 10min", "2024-11-30", false)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Add Goal Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp)
                .shadow(8.dp),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "Add New Goal",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                
                OutlinedTextField(
                    value = newGoal,
                    onValueChange = { newGoal = it },
                    label = { Text("Goal description") },
                    leadingIcon = { Icon(Icons.Filled.Add, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(top = 16.dp)
                ) {
                    Checkbox(
                        checked = reminder,
                        onCheckedChange = { reminder = it }
                    )
                    Text("Daily reminders")
                    Icon(Icons.Filled.Alarm, contentDescription = null, modifier = Modifier.size(20.dp))
                }

                Button(
                    onClick = { /* Add goal */ },
                    modifier = Modifier.align(Alignment.End),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Set Goal")
                }
            }
        }

        // Goals List
        LazyColumn {
            items(goals) { goal ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = goal.title,
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = "Due: ${goal.deadline}",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.Gray
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Switch(
                                checked = goal.reminderEnabled,
                                onCheckedChange = { }
                            )
                            Icon(
                                Icons.Filled.DateRange,
                                contentDescription = null,
                                tint = if (goal.reminderEnabled) GreenPrimary else Color.Gray
                            )
                        }
                    }
                }
            }
        }
    }
}

data class Goal(val title: String, val deadline: String, val reminderEnabled: Boolean)

