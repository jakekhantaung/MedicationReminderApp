package com.example.medicationreminderapp.presentation.reminder_list

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.medicationreminderapp.R
import com.example.medicationreminderapp.presentation.MainViewModel
import com.example.medicationreminderapp.presentation.Screen
import com.example.medicationreminderapp.presentation.cancelAlarm
import java.text.SimpleDateFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReminderListScreen(
    navController: NavController,
    viewModel: MainViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current
    val format = SimpleDateFormat("hh:mm a", Locale.getDefault())

    Scaffold(topBar = { TopAppBar(title = { Text(text = "Medication Reminder") },
        actions = {
            IconButton(onClick = {
                navController.navigate(Screen.AddReminderScreen.route)
            }) {
                Icon(imageVector = Icons.Default.Add, contentDescription = null)
            }
        })
    }) { paddingValues ->
        if (uiState.data.isEmpty()) {
            Box(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize(), contentAlignment = Alignment.Center
            ) {
                Text(text = "Nothing Found")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize()
            ) {
                items(uiState.data) { reminder ->
                    Card(modifier = Modifier.padding(8.dp)) {
                        Row(
                            modifier = Modifier.padding(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = reminder.name)
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(text = reminder.dosage)
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(text = format.format(reminder.timeInMillis))
                            }
                            if (reminder.isRepeat) {
                                IconButton(onClick = {
                                    cancelAlarm(context, reminder)
                                    viewModel.update(reminder.copy(isTaken = true, isRepeat = false))
                                }) {
                                    Icon(
                                        painter = painterResource(id = R.drawable.ic_schedule),
                                        contentDescription = null
                                    )
                                }
                            }
                            IconButton(onClick = {
                                cancelAlarm(context, reminder)
                                viewModel.delete(reminder)
                            }) {
                                Icon(
                                    painter = painterResource(id = R.drawable.ic_delete),
                                    contentDescription = null
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
