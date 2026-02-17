package com.example.medicationreminderapp.presentation.add_reminder

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.medicationreminderapp.domain.model.Reminder
import com.example.medicationreminderapp.presentation.MainViewModel
import com.example.medicationreminderapp.presentation.setUpAlarm
import com.example.medicationreminderapp.presentation.setUpPeriodicAlarm
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddReminderScreen(
    navController: NavController,
    viewModel: MainViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val isTimePickerVisible = remember { mutableStateOf(false) }
    val timePickerState = rememberTimePickerState()
    val format = remember { SimpleDateFormat("hh:mm a", Locale.getDefault()) }
    val timeInMillis = remember { mutableStateOf(0L) }

    if (isTimePickerVisible.value) {
        Dialog(onDismissRequest = {}) {
            Column {
                TimePicker(state = timePickerState)
                Row {
                    Button(onClick = {
                        isTimePickerVisible.value = !isTimePickerVisible.value
                    }) {
                        Text(text = "Cancel")
                    }

                    Button(onClick = {
                        val calendar = Calendar.getInstance().apply {
                            set(Calendar.HOUR_OF_DAY, timePickerState.hour)
                            set(Calendar.MINUTE, timePickerState.minute)
                        }
                        timeInMillis.value = calendar.timeInMillis
                        isTimePickerVisible.value = false
                    }) {
                        Text(text = "Confirm")
                    }
                }
            }
        }
    }

    Form(
        time = if (timeInMillis.value == 0L) "Select Time" else format.format(timeInMillis.value),
        onTimeClick = { isTimePickerVisible.value = true }
    ) { name, dosage, check ->
        val reminder = Reminder(
            name, dosage, timeInMillis.value, isTaken = false,
            isRepeat = check
        )
        viewModel.insert(reminder)
        if (check) {
            setUpPeriodicAlarm(context, reminder)
        } else {
            setUpAlarm(context, reminder)
        }
        navController.popBackStack()
    }
}

@Composable
fun Form(time: String, onTimeClick: () -> Unit, onClick: (String, String, Boolean) -> Unit = { _, _, _ -> }) {
    val name = remember { mutableStateOf("") }
    val dosage = remember { mutableStateOf("") }
    val isChecked = remember { mutableStateOf(false) }
    Column(
        modifier = Modifier
            .padding(12.dp)
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = name.value,
            onValueChange = { name.value = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            placeholder = { Text(text = "Name") }
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = dosage.value,
            onValueChange = { dosage.value = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            placeholder = { Text(text = "Dosage") }
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = time,
            onValueChange = {},
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onTimeClick.invoke() },
            enabled = false
        )
        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Schedule")
            Spacer(modifier = Modifier.width(12.dp))
            Switch(checked = isChecked.value, onCheckedChange = {
                isChecked.value = it
            })
        }
        Spacer(modifier = Modifier.height(12.dp))
        Button(onClick = {
            onClick.invoke(name.value, dosage.value, isChecked.value)
        }) {
            Text(text = "Save")
        }
        Spacer(modifier = Modifier.height(32.dp))
    }
}