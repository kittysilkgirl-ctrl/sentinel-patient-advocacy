package com.daniellemartin.maya

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.daniellemartin.maya.ui.dashboard.DashboardScreen
import com.daniellemartin.maya.ui.loading.LoadingScreen
import com.daniellemartin.maya.ui.theme.MayaTheme
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MayaTheme {
                var isLoading by remember { mutableStateOf(true) }

                LaunchedEffect(Unit) {
                    delay(2500.milliseconds)
                    isLoading = false
                }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Crossfade(
                        targetState = isLoading,
                        animationSpec = tween(durationMillis = 1000),
                        label = "SplashToDashboardCrossfade"
                    ) { loading ->
                        if (loading) {
                            LoadingScreen()
                        } else {
                            Box(modifier = Modifier.padding(innerPadding)) {
                                DashboardScreen()
                            }
                        }
                    }
                }
            }
        }
    }
}
