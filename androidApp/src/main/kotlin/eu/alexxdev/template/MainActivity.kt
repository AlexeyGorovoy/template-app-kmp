package eu.alexxdev.template

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import eu.alexxdev.template.core.designsystem.theme.TemplateAppTheme
import eu.alexxdev.template.navigation.TemplateAppNavigation


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TemplateAppTheme {
                TemplateAppNavigation()
            }
        }
    }
}
