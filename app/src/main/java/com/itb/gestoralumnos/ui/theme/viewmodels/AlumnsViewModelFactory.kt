package com.itb.gestoralumnos.ui.theme.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.itb.gestoralumnos.repository.AlumnosRepositoryImpl

class AlumnsViewModelFactory: ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(AlumnoViewModel::class.java)){

            val repository = AlumnosRepositoryImpl()
            return AlumnoViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")

    }
}