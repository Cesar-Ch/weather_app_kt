package com.example.wheatherapp.ui.screen

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.wheatherapp.R
import com.example.wheatherapp.data.repository.WeatherData
import com.example.wheatherapp.ui.OverlayGradient
import com.example.wheatherapp.ui.components.HoursDetails
import com.example.wheatherapp.ui.components.WeatherBackground
import com.example.wheatherapp.ui.components.WeatherCard
import com.example.wheatherapp.ui.getWeatherCondition
import com.example.wheatherapp.viewmodel.WeatherUiState
import com.example.wheatherapp.viewmodel.WeatherViewModel

@Composable
fun WeatherScreen(viewModel: WeatherViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) viewModel.loadWeather()
    }

    LaunchedEffect(Unit) {
        permissionLauncher.launch(android.Manifest.permission.ACCESS_FINE_LOCATION)
    }

    val background = when (val state = uiState) {
        is WeatherUiState.Success -> getWeatherCondition(state.data.weather.current.weather_code).background
        else -> R.drawable.night
    }

    Box(modifier = Modifier.fillMaxSize()) {
        WeatherBackground(background = background)

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(OverlayGradient)
        )

        when (val state = uiState) {
            is WeatherUiState.Loading -> {
                CircularProgressIndicator(
                    color = Color.White,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
            is WeatherUiState.Error -> {
                Text(
                    text = state.message,
                    color = Color.White,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
            is WeatherUiState.Success -> {
                WeatherContent(data = state.data)
            }
        }
    }
}

@Composable
fun WeatherContent(data: WeatherData) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {
        WeatherCard(
            modifier = Modifier.weight(1f),
            data = data
        )
        HoursDetails(
            modifier = Modifier.fillMaxWidth(),
            data = data
        )
    }
}