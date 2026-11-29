package com.example.dymcyber.repository

import com.example.dymcyber.model.Evaluacion
import com.example.dymcyber.model.ResultadoConsolidadoCandidata

class EvaluacionRepository(
    private val apiService: WimApiService = RetrofitClient.wimApiService
) {

    suspend fun obtenerPorCandidataId(candidataId: Long): Evaluacion? {
        return try {
            val respuesta = apiService.obtenerEvaluacionPorCandidata(candidataId)
            if (respuesta.isSuccessful) {
                respuesta.body()
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }

    suspend fun guardarEvaluacion(evaluacion: Evaluacion): Evaluacion? {
        return try {
            val respuesta = apiService.crearEvaluacion(evaluacion)
            if (respuesta.isSuccessful) {
                respuesta.body()
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }

    suspend fun obtenerResultadosConsolidados(): List<ResultadoConsolidadoCandidata> {
        val respuesta = apiService.obtenerResultadosConsolidados()
        if (respuesta.isSuccessful) {
            return respuesta.body().orEmpty()
        }
        throw IllegalStateException("Error al obtener resultados consolidados: ${respuesta.code()}")
    }
}
