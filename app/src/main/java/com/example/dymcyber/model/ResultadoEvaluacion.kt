package com.example.dymcyber.model

data class DetalleEvaluacionEvaluadora(
    val id: Long = 0,
    val evaluadoraId: String = "",
    val nombreEvaluadora: String = "",
    val notaLiderazgo: Int = 0,
    val notaTrayectoria: Int = 0,
    val notaImpacto: Int = 0,
    val notaInnovacion: Int = 0,
    val puntajePromedio: Double = 0.0,
    val observaciones: String = "",
    val fechaEvaluacion: Long = 0L
)

data class ResultadoConsolidadoCandidata(
    val candidataId: Long = 0,
    val nombre: String = "",
    val promedioFinal: Double = 0.0,
    val evaluacionesRealizadas: Long = 0,
    val totalEvaluadoras: Long = 0,
    val faltanEvaluadoras: Long = 0,
    val evaluaciones: List<DetalleEvaluacionEvaluadora> = emptyList()
)
