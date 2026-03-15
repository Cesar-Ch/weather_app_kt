package com.example.wheatherapp.data.model

data class WeatherResponse(
    val current: Current,
    val hourly: Hourly
)

data class Current(
    val temperature_2m: Double,
    val wind_speed_10m: Double,
    val relative_humidity_2m: Int,
    val rain: Double,
    val weather_code: Int
)

data class Hourly(
    val time: List<String>,
    val temperature_2m: List<Double>,
    val relative_humidity_2m: List<Int>,
    val wind_speed_10m: List<Double>,
    val rain: List<Double>
)