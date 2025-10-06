package com.itb.gestoralumnos.repository

import com.itb.gestoralumnos.data.model.Alumno

interface AlumnoRepository{
    suspend fun getAlumns(): List<Alumno> // se pone suspend para aquellas
    // funciones que se ejecutan en un hilo secundario, es decir usan corrutinas
    //suspend fun getProduct(id: Int): Product
}

// Cómo: Implementacion
class AlumnosRepositoryImpl(
): com.itb.gestoralumnos.repository.AlumnoRepository {
    override suspend fun getAlumns(): List<Alumno> {
        return listOf(
            Alumno(1, "Noel Méndez", 20, "https://avatar.iran.liara.run/public/boy?username=Noel", "DAM"),
            Alumno(2, "Juan Pérez", 22, "https://avatar.iran.liara.run/public/boy?username=Juan", "DAW"),
            Alumno(3, "Ana García", 21, "https://avatar.iran.liara.run/public/girl?username=Ana", "ASIX"),
            Alumno(4, "David López", 23, "https://avatar.iran.liara.run/public/boy?username=David", "DAM"),
            Alumno(5, "Laura Martínez", 20, "https://avatar.iran.liara.run/public/girl?username=Laura", "DAW"),
            Alumno(6, "Carlos Sánchez", 22, "https://avatar.iran.liara.run/public/boy?username=Carlos", "ASIX"),
            Alumno(7, "Sofía Gómez", 21, "https://avatar.iran.liara.run/public/girl?username=Sofia", "DAM"),
            Alumno(8, "Pablo Fernández", 23, "https://avatar.iran.liara.run/public/boy?username=Pablo", "DAW"),
            Alumno(9, "María Rodríguez", 20, "https://avatar.iran.liara.run/public/girl?username=Maria", "ASIX"),
            Alumno(10, "Adrián González", 22, "https://avatar.iran.liara.run/public/boy?username=Adrian", "DAM"),
            Alumno(11, "Elena Jiménez", 21, "https://avatar.iran.liara.run/public/girl?username=Elena", "DAW"),
            Alumno(12, "Diego Ruiz", 23, "https://avatar.iran.liara.run/public/boy?username=Diego", "ASIX"),
            Alumno(13, "Lucía Díaz", 20, "https://avatar.iran.liara.run/public/girl?username=Lucia", "DAM"),
            Alumno(14, "Jorge Romero", 22, "https://avatar.iran.liara.run/public/boy?username=Jorge", "DAW"),
            Alumno(15, "Cristina Moreno", 21, "https://avatar.iran.liara.run/public/girl?username=Cristina", "ASIX"),
            Alumno(16, "Álvaro Muñoz", 23, "https://avatar.iran.liara.run/public/boy?username=Alvaro", "DAM"),
            Alumno(17, "Paula Álvarez", 20, "https://avatar.iran.liara.run/public/girl?username=Paula", "DAW"),
            Alumno(18, "Javier Alonso", 22, "https://avatar.iran.liara.run/public/boy?username=Javier", "ASIX"),
            Alumno(19, "Sara Navarro", 21, "https://avatar.iran.liara.run/public/girl?username=Sara", "DAM"),
            Alumno(20, "Daniel Torres", 23, "https://avatar.iran.liara.run/public/boy?username=Daniel", "DAW")
        )
    }

}