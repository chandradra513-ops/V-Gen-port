package com.dimensity7100.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {

    companion object {
        init {
            System.loadLibrary("dimensity_core")
        }
    }

    external fun nativeGetCoreStatus(): String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val status = nativeGetCoreStatus()

        setContent {
            MaterialTheme {
                Column(
                    modifier = Modifier.padding(24.dp)
                ) {
                    Text("DIMENSITY 7100")
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Native Core:")
                    Text(status)
                }
            }
        }
    }
}