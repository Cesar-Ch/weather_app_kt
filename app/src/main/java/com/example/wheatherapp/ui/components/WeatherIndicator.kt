package com.example.wheatherapp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.wheatherapp.R
import com.example.wheatherapp.ui.CardBackground
import com.example.wheatherapp.ui.TextSoftGray
import com.example.wheatherapp.ui.TextWhite
import kotlin.math.roundToInt

@Composable
fun WeatherIndicatorsRow(humidity: Int, windSpeed: Double, rain: Double) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        WeatherIndicator(image = R.drawable.humidity, value = "$humidity%",                   label = "Humidity")
        WeatherIndicator(image = R.drawable.wind,     value = "${windSpeed.roundToInt()}km/h", label = "Wind Speed")
        WeatherIndicator(image = R.drawable.umbrella, value = "${rain}mm",                    label = "Rain")
    }
}
@Composable
fun WeatherIndicator(
    modifier: Modifier = Modifier,
    image: Int,
    value: String,
    label: String
) {
    Card(
        modifier = modifier.width(100.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground)
    ) {
        Column(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = image),
                contentDescription = label,
                colorFilter = ColorFilter.tint(TextWhite),
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                color = TextWhite,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
            Text(
                text = label,
                color = TextSoftGray,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.W300,
                fontSize = 11.sp
            )
        }
    }
}