package com.itb.gestoralumnos.navigation

import android.R.attr.type
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.itb.gestoralumnos.ui.theme.viewmodels.AlumnoViewModel
import com.itb.gestoralumnos.ui.theme.views.AlumnDetailView
import com.itb.gestoralumnos.ui.theme.views.AlumnoListView

sealed class AppDestination(val route: String){
    object AlumnsList: AppDestination("alumnslist")
    // si la aplicacion necesita un parametro hay que crearla.
    // en caso contrario no
    object AlumnDetail: AppDestination("alumnDetail/{alumnId}"){
        fun createRoute(alumnId: Int) = "alumnDetail/$alumnId"
    }

}

@Composable
fun AppNavHost(
    viewModel: AlumnoViewModel,
    navController: NavController,
    modifier: Modifier = Modifier
){
    NavHost(
        navController = navController as NavHostController,
        startDestination = AppDestination.AlumnsList.route,
        modifier = modifier
    ){
        composable(AppDestination.AlumnsList.route){
            AlumnoListView(
                viewModel = viewModel,
                onAlumnoClick = { alumnoId ->
                    navController.navigate(AppDestination.AlumnDetail.createRoute(alumnoId))
                }

            )
        }

        composable(
            AppDestination.AlumnDetail.route,
            arguments = listOf(
                navArgument("alumnId"){

                    type = NavType.IntType
                }
            )
        ){
                backStackEntry ->
            val alumnId = backStackEntry.arguments?.getInt("alumnId")
            if(alumnId != null){
                AlumnDetailView(
                    alumnoId = alumnId,
                    viewModel = viewModel,
                    navController = navController,

                    modifier = Modifier
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center

                ){
                    Text(text = "Error al cargar el alumno")
                }
            }

        }
    }


}