package com.example.dymcyber.repository

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object SesionManager {
    @Volatile
    var token: String? = null
}

object RetrofitClient {

    private const val BASE_URL = "http://10.0.2.2:8080/api/"

    private val clienteHttp = OkHttpClient.Builder()
        .addInterceptor { cadena ->
            val peticionOriginal = cadena.request()
            val tokenActual = SesionManager.token
            val peticionFinal = if (!tokenActual.isNullOrBlank()) {
                peticionOriginal.newBuilder()
                    .header("Authorization", "Bearer $tokenActual")
                    .build()
            } else {
                peticionOriginal
            }
            cadena.proceed(peticionFinal)
        }
        .build()

    val wimApiService: WimApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(clienteHttp)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(WimApiService::class.java)
    }
}
