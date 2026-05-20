package com.example.tasksimulator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

class MainActivity : ComponentActivity() {

    private val viewModel: TaskViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            MaterialTheme {

                TaskScreen(viewModel)
            }
        }
    }
}

@Composable
fun TaskScreen(viewModel: TaskViewModel) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "🧵 Task Simulator",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (uiState.isLoading) {

            CircularProgressIndicator()
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = uiState.message)

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { viewModel.runBlockingTask() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("❌ Tarea Bloqueante")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { viewModel.runAsyncTask() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("✅ Tarea Asíncrona")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { viewModel.runParallelTasks() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("🚀 Paralelo")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { viewModel.runSequentialTasks() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("📋 Secuencial")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { viewModel.runCounterTask() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("⏱ Contador")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { viewModel.runFailingTask() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("❌ Error")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { viewModel.runCancellableTask() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("🧵 Cancelable")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { viewModel.cancelCurrentTask() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("🛑 Cancelar")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(Color.Black)
                .padding(8.dp)
        ) {

            LazyColumn {

                items(uiState.log) { item ->

                    Text(
                        text = item,
                        color = Color.Green
                    )
                }
            }
        }
    }
}