package de.wohnraumkompass.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import de.wohnraumkompass.android.ui.WohnraumKompassApp
import de.wohnraumkompass.android.ui.theme.WohnraumKompassTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WohnraumKompassTheme {
                WohnraumKompassApp()
            }
        }
    }
}
