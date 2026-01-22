package com.corregedoria.processos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.corregedoria.processos.ui.AppNavigation
import com.corregedoria.processos.ui.theme.CorregedoriaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CorregedoriaTheme {
                AppNavigation()
            }
        }
    }
}