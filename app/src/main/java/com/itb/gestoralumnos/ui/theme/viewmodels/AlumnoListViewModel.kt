package com.itb.gestoralumnos.ui.theme.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.itb.gestoralumnos.data.model.Alumno
import com.itb.gestoralumnos.repository.AlumnoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable

@Serializable
sealed interface AlumnListUIState{
    @Serializable
    data class Error(val message: String): AlumnListUIState
    @Serializable
    object Loading: AlumnListUIState
    @Serializable
    data class Success(val alumns: List<Alumno>): AlumnListUIState
}

class AlumnoViewModel(
    private val repository: AlumnoRepository
): ViewModel() {

    private val _uiState = MutableStateFlow<AlumnListUIState>(AlumnListUIState.Loading)
    val uiState: StateFlow<AlumnListUIState> = _uiState.asStateFlow()

    // Declaracion de variables relacionadas con el producto seleccionado
    private val _selectedAlumn = MutableStateFlow<Alumno?>(null)
    val selectedAlumn: StateFlow<Alumno?> = _selectedAlumn.asStateFlow()
    // asStateFlow es para comunicarlo con la visa

    init {
        fetchAlumns()
    }

    // fecth = get = obtener
    fun fetchAlumns(){
        // Lanzar corrutina
        viewModelScope.launch {
            _uiState.value = AlumnListUIState.Loading
            try {
                val alumns = repository.getAlumns()
                //val products = repository.getProducts()
                _uiState.value = AlumnListUIState.Success(alumns)
            } catch (e: Exception){
                _uiState.value = AlumnListUIState.Error(e.message ?: "Error desconocido")

            }
        }
    }

    fun selectAlumn(alumnoId: Int){
        // en que estado estoy como app?
        val currentState = _uiState.value
        if(currentState is AlumnListUIState.Success){
            val alumno = currentState.alumns.find { it.id == alumnoId }
            _selectedAlumn.value = alumno
        } else {
            println("Error: No se puede seleccionar el alumno con id $alumnoId")
        }
    }

    fun clearSelectedProduct(){
        _selectedAlumn.value = null
    }
}