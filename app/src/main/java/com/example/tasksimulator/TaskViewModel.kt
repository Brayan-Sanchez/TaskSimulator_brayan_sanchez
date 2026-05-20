package com.example.tasksimulator

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

data class TaskUiState(
    val isLoading: Boolean = false,
    val message: String = "Presiona un botón",
    val log: List<String> = emptyList()
)

class TaskViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(TaskUiState())
    val uiState: StateFlow<TaskUiState> = _uiState

    private var currentJob: Job? = null

    private fun addLog(entry: String) {

        val current = _uiState.value.log.toMutableList()

        current.add(0, entry)

        _uiState.value = _uiState.value.copy(
            log = current
        )
    }

    fun runBlockingTask() {

        addLog("⏳ Tarea bloqueante iniciada")

        _uiState.value = _uiState.value.copy(
            isLoading = true,
            message = "Ejecutando tarea bloqueante..."
        )

        Thread.sleep(4000)

        _uiState.value = _uiState.value.copy(
            isLoading = false,
            message = "Tarea bloqueante terminada"
        )

        addLog("✅ Tarea bloqueante completada")
    }

    fun runAsyncTask() {

        viewModelScope.launch {

            addLog("🚀 Tarea asíncrona iniciada")

            _uiState.value = _uiState.value.copy(
                isLoading = true,
                message = "Ejecutando tarea asíncrona..."
            )

            withContext(Dispatchers.IO) {
                delay(4000)
            }

            _uiState.value = _uiState.value.copy(
                isLoading = false,
                message = "Tarea asíncrona terminada"
            )

            addLog("✅ Tarea asíncrona completada")
        }
    }

    fun runParallelTasks() {

        viewModelScope.launch {

            _uiState.value = _uiState.value.copy(
                isLoading = true,
                message = "Ejecutando tareas en paralelo..."
            )

            val start = System.currentTimeMillis()

            val job1 = launch(Dispatchers.IO) {
                delay(2000)
                addLog("✔ Tarea 1 lista")
            }

            val job2 = launch(Dispatchers.IO) {
                delay(3000)
                addLog("✔ Tarea 2 lista")
            }

            val job3 = launch(Dispatchers.IO) {
                delay(1500)
                addLog("✔ Tarea 3 lista")
            }

            job1.join()
            job2.join()
            job3.join()

            val time = (System.currentTimeMillis() - start) / 1000.0

            _uiState.value = _uiState.value.copy(
                isLoading = false,
                message = "Paralelo terminado en ${time}s"
            )
        }
    }

    fun runSequentialTasks() {

        viewModelScope.launch {

            _uiState.value = _uiState.value.copy(
                isLoading = true,
                message = "Ejecutando tareas secuenciales..."
            )

            val start = System.currentTimeMillis()

            withContext(Dispatchers.IO) {

                delay(2000)
                addLog("✔ Tarea 1 lista")

                delay(3000)
                addLog("✔ Tarea 2 lista")

                delay(1500)
                addLog("✔ Tarea 3 lista")
            }

            val time = (System.currentTimeMillis() - start) / 1000.0

            _uiState.value = _uiState.value.copy(
                isLoading = false,
                message = "Secuencia terminada en ${time}s"
            )
        }
    }

    fun runCounterTask() {

        viewModelScope.launch {

            _uiState.value = _uiState.value.copy(
                isLoading = true
            )

            for (i in 0..10) {

                _uiState.value = _uiState.value.copy(
                    message = "Contador: $i"
                )

                delay(1000)
            }

            _uiState.value = _uiState.value.copy(
                isLoading = false,
                message = "Contador terminado"
            )
        }
    }

    fun runFailingTask() {

        viewModelScope.launch {

            try {

                _uiState.value = _uiState.value.copy(
                    isLoading = true,
                    message = "Simulando error..."
                )

                delay(2000)

                throw Exception("Fallo de red simulado")

            } catch (e: Exception) {

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    message = "Ocurrió un error"
                )

                addLog("❌ ${e.message}")
            }
        }
    }

    fun runCancellableTask() {

        currentJob = viewModelScope.launch {

            try {

                _uiState.value = _uiState.value.copy(
                    isLoading = true,
                    message = "Tarea cancelable..."
                )

                for (i in 1..10) {

                    _uiState.value = _uiState.value.copy(
                        message = "Progreso ${i * 10}%"
                    )

                    delay(1000)
                }

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    message = "Tarea completada"
                )

            } catch (e: Exception) {

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    message = "Tarea cancelada"
                )
            }
        }
    }

    fun cancelCurrentTask() {
        currentJob?.cancel()
    }

    fun clearLog() {

        _uiState.value = TaskUiState()
    }
}