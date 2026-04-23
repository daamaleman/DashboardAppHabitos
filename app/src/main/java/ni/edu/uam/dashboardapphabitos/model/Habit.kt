package ni.edu.uam.dashboardapphabitos.model

import androidx.compose.ui.graphics.Color

data class Habit(
    val id: Int,
    val name: String,
    val category: String,
    val isCompleted: Boolean = false,
    val color: androidx.compose.ui.graphics.Color,
    val timeOfDay: String = "Mañana",
    val subtitle: String = "",
    val tag: String = ""
)

data class UserProfile(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val streak: Int = 0,
    val completedHabits: Int = 0,
    val notificationsEnabled: Boolean = true,
    val imageUri: android.net.Uri? = null,
    val isRegistered: Boolean = false
)
