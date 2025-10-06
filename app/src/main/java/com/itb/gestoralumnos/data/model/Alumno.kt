package com.itb.gestoralumnos.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Alumno (
    val id: Int,
    val name: String,
    val age: Int,
    val image: String,
    val course: String
)