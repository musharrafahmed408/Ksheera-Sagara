package com.ksheerasagara

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.ksheerasagara.ui.navigation.KsheeraSagaraNavGraph
import com.ksheerasagara.ui.theme.KsheeraSagaraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KsheeraSagaraTheme {
                KsheeraSagaraNavGraph()
            }
        }
    }
}
