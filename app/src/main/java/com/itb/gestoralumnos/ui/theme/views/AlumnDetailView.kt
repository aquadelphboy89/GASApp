package com.itb.gestoralumnos.ui.theme.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBarDefaults.colors
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import com.itb.gestoralumnos.R
import com.itb.gestoralumnos.data.model.Alumno
import com.itb.gestoralumnos.ui.theme.viewmodels.AlumnoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlumnDetailView(
    alumnoId: Int,
    viewModel: AlumnoViewModel,
    navController: NavController,
    modifier : Modifier
){
    LaunchedEffect(alumnoId){
        viewModel.selectAlumn(alumnoId)

    }

    val alumn by viewModel.selectedAlumn.collectAsState()
    // Estructura
    Scaffold (
        modifier = Modifier
            .fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(        text = alumn?.name?.let { "Detalles alumno: $it" } ?: "Cargando...",
                        color = Color.Yellow
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Magenta
                ),
                navigationIcon = {
                    IconButton (
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back_to_list)
                        )
                    }
                }
            )
        }
    ){ innerPadding ->

        when {
            alumn == null -> {
                Column (
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ){
                    Text(
                        text = "Alumno no encontrado o en proceso de carga"
                    )
                    Spacer(
                        modifier = Modifier
                            .height(16.dp)
                    )
                    CircularProgressIndicator() // La carga circular
                }
            }
            else -> {
                ContentAlumnDetailView(alumn!!, navController, viewModel,
                    modifier = Modifier.padding(innerPadding))
            }
        }
    }
}

@Composable
fun ContentAlumnDetailView(alumn: Alumno, navController: NavController, viewModel: AlumnoViewModel, modifier: Modifier = Modifier) {
    Column (
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()) // si el contenido sobrepasa
            // te permite hacer scroll, igual que un LazyColumn
            .background(Color.Green)

    ){
        Text(
            text = alumn.id.toString(),
            textAlign = TextAlign.Center,       // 2. Centra el texto dentro de ese espacio
            fontWeight = FontWeight.Bold,        // 3. Pone el texto en negrita
            fontSize = 50.sp,
            color = Color.Blue,
            modifier = Modifier
                .padding(top = 50.dp, start = 50.dp)
        )
        Spacer(
            modifier = Modifier
                .height(16.dp)
        )
        Image(
            painter = rememberAsyncImagePainter(
                ImageRequest.Builder(LocalContext.current)
                    .data(data = alumn.image)
                    .apply(block = fun ImageRequest.Builder.() {
                        crossfade(true)
                    })
                    .build()
            ),
            contentDescription = "Alumno ${alumn.name}",
            modifier = Modifier
                .fillMaxSize()
                .height(300.dp)
                .padding(start = 16.dp, end = 16.dp),
            contentScale = ContentScale.Fit
        )


        Text(
            text = alumn.name,
            fontWeight = FontWeight.Bold,       // 3. Pone el texto en negrita
            fontSize = 16.sp
        )

        Text(
            text = "Edad: ${alumn.age} edad",
            fontSize = 12.sp
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = "Curso: ${alumn.course}",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(Modifier.height(4.dp))

        Button(
            onClick = {
                viewModel.clearSelectedProduct()
                navController.popBackStack()
            },
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = 16.dp)
        ) {
            Text(
                text = "Volver a la lista de alumnos"
            )
        }


    }
}