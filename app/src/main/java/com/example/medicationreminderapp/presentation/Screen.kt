package com.example.medicationreminderapp.presentation

sealed class Screen(val route: String) {
    object ReminderListScreen : Screen("reminder_list_screen")
    object AddReminderScreen : Screen("add_reminder_screen")
}