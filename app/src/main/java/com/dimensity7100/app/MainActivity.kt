
package com.dimensity7100.app

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                DimensityApp()
            }
        }
    }
}

@Composable
fun DimensityApp() {
    val device = Build.MODEL
    val androidVersion = Build.VERSION.RELEASE
    val sdk = Build.VERSION.SDK_INT
    val abi = Build.SUPPORTED_ABIS.firstOrNull() ?: "Unknown"

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            Text(
                text = "DIMENSITY 7100",
                style = MaterialTheme.typography.headlineMedium
            )

            Text(
                text = "Native Android System",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(24.dp))

            InfoCard("Device Model", device)
            InfoCard("Android Version", androidVersion)
            InfoCard("SDK Version", sdk.toString())
            InfoCard("CPU Architecture", abi)

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Welcome to Dimensity 7100",
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = "Aplikasi Android Native berbasis Kotlin.",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
fun InfoCard(title: String, value: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}
