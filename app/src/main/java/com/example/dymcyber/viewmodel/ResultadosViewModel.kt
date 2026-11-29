package com.example.dymcyber.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dymcyber.model.ResultadoConsolidadoCandidata
import com.example.dymcyber.repository.EvaluacionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ResultadosViewModel(
    private val repository: EvaluacionRepository = EvaluacionRepository()
) : ViewModel() {

    private val _resultados = MutableStateFlow<List<ResultadoConsolidadoCandidata>?>(null)
    val resultados: StateFlow<List<ResultadoConsolidadoCandidata>?> = _resultados.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun cargarResultados() {
        viewModelScope.launch {
            _error.value = null
            try {
                _resultados.value = repository.obtenerResultadosConsolidados()
            } catch (e: Exception) {
                _error.value = "No se pudieron cargar los resultados desde el servidor"
                if (_resultados.value == null) {
                    _resultados.value = emptyList()
                }
            }
        }
    }

    fun calcularPromedioGeneral(lista: List<ResultadoConsolidadoCandidata>): Double {
        val evaluadas = lista.filter { it.evaluacionesRealizadas > 0 }
        if (evaluadas.isEmpty()) {
            return 0.0
        }
        val promedio = evaluadas.sumOf { it.promedioFinal } / evaluadas.size
        return Math.round(promedio * 10.0) / 10.0
    }
}
