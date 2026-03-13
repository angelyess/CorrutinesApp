package com.example.corrutinesapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


class MainViewModel: ViewModel() {

    //var resultState by mutableStateOf("")
        //private set
    var countTime1 by mutableStateOf(0)
        private set
    var countTime2 by mutableStateOf(0)
        private set

    private var job: Job? = null  // Variable para almacenar la corrutina

    fun fetchData(){ // Función para el primer botón (Iniciar)

        // Cancelamos la corrutina anterior si existe
        job?.cancel()

        // Reiniciamos los valores
        countTime1 = 0
        countTime2 = 0

        // Lanzamos la corrutina principal
        job = viewModelScope.launch {
            ejecutarContador1()
            ejecutarContador2()
        }
    }
    // Funcion contador 1
    private suspend fun ejecutarContador1() {
        for (i in 1..10) {
            delay(1000)
            countTime1 = i
        }
    }
    // Funcion contador 2
    private suspend fun ejecutarContador2() {
        for (i in 1..10) {
            delay(1000)
            countTime2 = i
        }
    }

    // Función para cancelar contadores
    fun cancelarContadores() {
        job?.cancel()
    }
}




/*    fun bloqueoApp(){ Proceso sincronooooo
        Thread.sleep(5000)
        resultState = "Respuesta obtenida de la Web"

    }*/
