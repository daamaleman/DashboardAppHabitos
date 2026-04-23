package ni.edu.uam.dashboardapphabitos.viewmodel

import android.net.Uri
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import ni.edu.uam.dashboardapphabitos.model.Habit
import ni.edu.uam.dashboardapphabitos.model.UserProfile

class HabitViewModel : ViewModel() {

    // Lista de hábitos del usuario actual
    private val _habits = MutableStateFlow<List<Habit>>(emptyList())
    val habits: StateFlow<List<Habit>> = _habits.asStateFlow()

    // Base de datos local de usuarios registrados (Simulada para esta sesión)
    private val _registeredUsers = mutableListOf<UserProfile>()

    // Usuario actualmente logueado
    private val _userProfile = MutableStateFlow<UserProfile?>(null)
    val userProfile: StateFlow<UserProfile?> = _userProfile.asStateFlow()

    // Filtro de tiempo actual
    private val _selectedTime = MutableStateFlow("Mañana")
    val selectedTime: StateFlow<String> = _selectedTime.asStateFlow()

    fun setSelectedTime(time: String) {
        _selectedTime.value = time
    }

    fun register(name: String, email: String, password: String, imageUri: Uri?): Boolean {
        if (_registeredUsers.any { it.email == email }) return false
        
        val newUser = UserProfile(
            name = name,
            email = email,
            password = password,
            imageUri = imageUri,
            isRegistered = true
        )
        _registeredUsers.add(newUser)
        _userProfile.value = newUser
        return true
    }

    fun login(email: String, password: String): Boolean {
        val user = _registeredUsers.find { it.email == email && it.password == password }
        return if (user != null) {
            _userProfile.value = user
            // Al loguear, podríamos cargar sus hábitos específicos aquí
            true
        } else {
            false
        }
    }

    fun logout() {
        _userProfile.value = null
        _habits.value = emptyList()
    }

    fun addHabit(name: String, category: String, color: Color) {
        val newHabit = Habit(
            id = (_habits.value.maxOfOrNull { it.id } ?: 0) + 1,
            name = name,
            category = category,
            color = color,
            timeOfDay = _selectedTime.value,
            subtitle = "Descripción breve",
            tag = "HABIT"
        )
        _habits.update { it + newHabit }
    }

    fun toggleHabit(habitId: Int) {
        _habits.update { currentList ->
            currentList.map {
                if (it.id == habitId) it.copy(isCompleted = !it.isCompleted) else it
            }
        }
    }

    fun updateNotifications(enabled: Boolean) {
        _userProfile.update { it?.copy(notificationsEnabled = enabled) }
    }
}
