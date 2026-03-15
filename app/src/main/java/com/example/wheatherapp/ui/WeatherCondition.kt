package com.example.wheatherapp.ui

import com.example.wheatherapp.R

data class WeatherCondition(
    val title: String,
    val description: String,
    val background: Int
)

fun getWeatherCondition(code: Int): WeatherCondition {
    return when (code) {
        0 -> WeatherCondition(
            title = "Clear Sky",
            description = "Perfect day to go outside.",
            background = R.drawable.night
        )
        1, 2, 3 -> WeatherCondition(
            title = "Cloudy",
            description = "Gray mode activated.",
            background = R.drawable.night
        )
        45, 48 -> WeatherCondition(
            title = "Foggy",
            description = "Can't see a thing out there.",
            background = R.drawable.night
        )
        51, 53, 55 -> WeatherCondition(
            title = "Drizzle",
            description = "Grab a light jacket.",
            background = R.drawable.night
        )
        61, 63, 65 -> WeatherCondition(
            title = "Rainy",
            description = "Don't forget your umbrella.",
            background = R.drawable.night
        )
        71, 73, 75 -> WeatherCondition(
            title = "Snowy",
            description = "Let it snow, let it snow.",
            background = R.drawable.night
        )
        80, 81, 82 -> WeatherCondition(
            title = "Showers",
            description = "On and off rain today.",
            background = R.drawable.night
        )
        95, 96, 99 -> WeatherCondition(
            title = "Thunderstorm",
            description = "Stay inside if you can.",
            background = R.drawable.night
        )
        else -> WeatherCondition(
            title = "Unknown",
            description = "Weather is a mystery today.",
            background = R.drawable.night
        )
    }
}