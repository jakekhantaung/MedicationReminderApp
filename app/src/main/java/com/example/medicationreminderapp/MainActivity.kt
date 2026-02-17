package com.example.medicationreminderapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.medicationreminderapp.presentation.Screen
import com.example.medicationreminderapp.presentation.add_reminder.AddReminderScreen
import com.example.medicationreminderapp.presentation.reminder_list.ReminderListScreen
import com.example.medicationreminderapp.ui.theme.MedicationReminderAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MedicationReminderAppTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    NavHost(
                        navController = navController,
                        startDestination = Screen.ReminderListScreen.route
                    ) {
                        composable(route = Screen.ReminderListScreen.route) {
                            ReminderListScreen(navController)
                        }
                        composable(route = Screen.AddReminderScreen.route) {
                            AddReminderScreen(navController)
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    MedicationReminderAppTheme {
        val navController = rememberNavController()
        NavHost(
            navController = navController,
            startDestination = Screen.ReminderListScreen.route
        ) {
            composable(route = Screen.ReminderListScreen.route) {
                ReminderListScreen(navController)
            }
            composable(route = Screen.AddReminderScreen.route) {
                AddReminderScreen(navController)
            }
        }
    }
}