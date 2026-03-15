package com.example.wheatherapp.data.repository

import android.annotation.SuppressLint
import android.content.Context
import android.location.Geocoder
import com.example.wheatherapp.data.model.WeatherResponse
import com.google.android.gms.location.LocationServices
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.suspendCancellableCoroutine
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query
import java.util.Locale
import kotlin.coroutines.resume

interface WeatherApi {
    @GET("forecast")
    suspend fun getWeather(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current") current: String = "temperature_2m,wind_speed_10m,relative_humidity_2m,rain,weather_code",
        @Query("hourly") hourly: String = "temperature_2m,rain,relative_humidity_2m,wind_speed_10m"
    ): WeatherResponse
}

data class WeatherData(
    val cityName: String,
    val weather: WeatherResponse
)

class WeatherRepository(private val context: Context) {

    private val api = Retrofit.Builder()
        .baseUrl("https://api.open-meteo.com/v1/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(WeatherApi::class.java)

    @SuppressLint("MissingPermission")
    suspend fun getWeatherData(): WeatherData = suspendCancellableCoroutine { continuation ->
        val fusedLocation = LocationServices.getFusedLocationProviderClient(context)

        fusedLocation.lastLocation.addOnSuccessListener { location ->
            if (location == null) {
                continuation.cancel(Exception("No se pudo obtener la ubicación"))
                return@addOnSuccessListener
            }

            val geocoder = Geocoder(context, Locale.getDefault())
            var cityName = "Unknown"

            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
                geocoder.getFromLocation(location.latitude, location.longitude, 1) { addresses ->
                    cityName = addresses.firstOrNull()?.locality ?: "Unknown"
                }
            } else {
                @Suppress("DEPRECATION")
                cityName = geocoder.getFromLocation(location.latitude, location.longitude, 1)
                    ?.firstOrNull()?.locality ?: "Unknown"
            }

            MainScope().launch {
                try {
                    val weather = api.getWeather(location.latitude, location.longitude)
                    continuation.resume(WeatherData(cityName, weather))
                } catch (e: Exception) {
                    continuation.cancel(e)
                }
            }
        }.addOnFailureListener {
            continuation.cancel(it)
        }
    }
}