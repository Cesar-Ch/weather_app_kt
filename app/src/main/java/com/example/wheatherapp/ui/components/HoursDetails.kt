package com.example.wheatherapp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.wheatherapp.R
import com.example.wheatherapp.data.repository.WeatherData
import kotlin.math.roundToInt

@Composable
fun HoursDetails(modifier: Modifier = Modifier, data: WeatherData) {
    val hourlyItems = data.weather.hourly.time
        .take(24)
        .mapIndexed { index, time ->
            Triple(
                time.substring(11, 16),
                data.weather.hourly.temperature_2m[index].roundToInt(),
                data.weather.hourly.wind_speed_10m[index].roundToInt()
            )
        }

    Box(
        modifier = modifier
            .shadow(
                elevation = 20.dp,
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                ambientColor = Color.White
            )
            .background(
                color = Color.White,
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
            )
            .navigationBarsPadding()
            .padding(vertical = 20.dp, horizontal = 16.dp)
    ) {
        Column {
            Text(
                text = "Hourly forecast",
                color = Color(0xFF64748B),
                fontSize = 12.sp,
                fontWeight = FontWeight.W500,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(hourlyItems) { (hour, temp, _) ->
                    HourItem(hour = hour, image = R.drawable.cloudy_sunny, temp = "$temp°")
                }
            }
        }
    }
}

@Composable
fun HourItem(hour: String, image: Int, temp: String) {
    Column(
        modifier = Modifier
            .border(1.dp, Color(0xFFCBD5E1), RoundedCornerShape(16.dp))
            .padding(horizontal = 12.dp, vertical = 10.dp)
            .width(58.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = hour,
            fontSize = 11.sp,
            color = Color(0xFF64748B),
            fontWeight = FontWeight.W300
        )
        Spacer(modifier = Modifier.height(8.dp))
        Image(
            painter = painterResource(id = image),
            contentDescription = null,
            modifier = Modifier.size(22.dp),
            colorFilter = ColorFilter.tint(Color(0xFF334155))
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = temp,
            fontSize = 14.sp,
            color = Color(0xFF1E293B),
            fontWeight = FontWeight.Bold
        )
    }
}