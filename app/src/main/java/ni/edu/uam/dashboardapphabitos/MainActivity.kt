package ni.edu.uam.dashboardapphabitos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import ni.edu.uam.dashboardapphabitos.navigation.AppNavigation
import ni.edu.uam.dashboardapphabitos.ui.theme.DashboardAppHabitosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DashboardAppHabitosTheme {
                AppNavigation()
            }
        }
    }
}
