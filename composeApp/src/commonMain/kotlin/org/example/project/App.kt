package org.example.project

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.project.map.Map
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.koinInject

@Composable
@Preview
fun App() {
    MaterialTheme {
        MapIntentScreen()
    }
}

@Composable
fun MapIntentScreen(){
    val map = koinInject<Map>()

    val latitude = 35.74472
    val longitude = 51.37528
    val label = "Milad Tower"

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Latitude: $latitude")
        Spacer(modifier = Modifier.padding(vertical = 10.dp))
        Text(text = "Longitude: $longitude")
        Spacer(modifier = Modifier.padding(vertical = 10.dp))
        Text(text = "Label: $label")

        Spacer(modifier = Modifier.padding(vertical = 30.dp))
        Button(
            onClick = {
                map.openMap(latitude, longitude, label)
            }
        ) {
            Text("Open This Location")
        }
    }
}