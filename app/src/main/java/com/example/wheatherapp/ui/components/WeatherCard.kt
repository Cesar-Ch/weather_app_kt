package com.example.wheatherapp.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.wheatherapp.data.repository.WeatherData
import com.example.wheatherapp.ui.TextWhite
import com.example.wheatherapp.ui.getWeatherCondition
import kotlin.math.roundToInt

@Composable
fun WeatherCard(modifier: Modifier = Modifier, data: WeatherData) {
    val condition = getWeatherCondition(data.weather.current.weather_code)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 48.dp, horizontal = 24.dp)
    ) {
        WeatherHeader(
            city = data.cityName,
            temperature = data.weather.current.temperature_2m.roundToInt()
        )
        Spacer(modifier = Modifier.height(16.dp))
        WeatherTitle(title = condition.title, description = condition.description)
        Spacer(modifier = Modifier.height(32.dp))
        WeatherIndicatorsRow(
            humidity = data.weather.current.relative_humidity_2m,
            windSpeed = data.weather.current.wind_speed_10m,
            rain = data.weather.current.rain
        )
    }
}

@Composable
fun WeatherHeader(city: String, temperature: Int) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = "Location",
                tint = TextWhite,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = city,
                color = TextWhite,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "$temperature°",
            color = TextWhite,
            fontSize = 112.sp,
            fontWeight = FontWeight.Bold,
        )
    }
}

@Composable
fun WeatherTitle(title: String, description: String) {
    Column {
        Text(
            text = title,
            fontSize = 56.sp,
            lineHeight = 60.sp,
            style = TextStyle(
                color = TextWhite,
                drawStyle = Stroke(width = 2f)
            )
        )
        Text(
            text = description,
            color = TextWhite,
            fontWeight = FontWeight.Bold,
            fontSize = 56.sp,
            lineHeight = 60.sp
        )
    }
}