package com.turismolgsm.app.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import com.turismolgsm.app.core.ui.components.MySplashScreen
import com.turismolgsm.app.core.ui.screen.MainScreen
import com.turismolgsm.app.core.ui.theme.TurismolgsmTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

class MainActivity : ComponentActivity() {
    private var keepSplashOnScreen = true
    private var showComposeSplash by mutableStateOf(true)
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        splashScreen.setKeepOnScreenCondition { keepSplashOnScreen }
        lifecycleScope.launch {
            delay(1000L.milliseconds)
            keepSplashOnScreen = false
            delay(3000L.milliseconds)
            showComposeSplash = false
        }
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TurismolgsmTheme(darkTheme = false) {
                if (showComposeSplash) {
                    MySplashScreen()
                } else {
                    MainScreen()
                }
            }
        }
    }
}
