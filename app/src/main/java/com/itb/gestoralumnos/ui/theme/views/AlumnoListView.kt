package com.itb.gestoralumnos.ui.theme.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import com.itb.gestoralumnos.data.model.Alumno
import com.itb.gestoralumnos.ui.theme.viewmodels.AlumnListUIState
import com.itb.gestoralumnos.ui.theme.viewmodels.AlumnoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlumnoListView(
    viewModel: AlumnoViewModel,
    onAlumnoClick: (Int) -> Unit
){
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    Scaffold (
        modifier = Modifier
            .fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Detalle del alumno", color = Color.Green)
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Red
                )
            )
        }
    ){ innerPadding ->
        ContentAlumnView(uiState, onAlumnoClick, modifier = Modifier.padding(innerPadding))

    }
}

@Composable
fun ContentAlumnView(
    uiState: AlumnListUIState,
    onAlumnoClick: (Int) -> Unit,
    modifier: Modifier = Modifier
){
    when(uiState){
        is AlumnListUIState.Success -> {
            if(uiState.alumns.isEmpty()){
                Text(text = "No hay alumnos")
            }
            else{
                LazyColumn(
                    modifier = modifier
                        .fillMaxSize()
                        .background(Color.Yellow),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ){
                    items(uiState.alumns){ alumn ->
                        AlumnItem(alumn, onAlumnoClick, modifier = Modifier)
                    }
                }

            }
        }

        is AlumnListUIState.Error -> {
            Text(text = uiState.message)
        }

        is AlumnListUIState.Loading -> {
            Text(text = "Cargando...")
        }



    }
}

@Composable
fun AlumnItem(alumno: Alumno, onAlumnoClick: (Int) -> Unit, modifier: Modifier.Companion) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onAlumnoClick(alumno.id) },
        colors = CardDefaults.cardColors(
            containerColor = Color.Cyan
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ){
        Row (
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ){
            Text(
                text = alumno.id.toString(),
                textAlign = TextAlign.Center,       // 2. Centra el texto dentro de ese espacio
                fontWeight = FontWeight.Bold,        // 3. Pone el texto en negrita
                fontSize = 50.sp,
                color = Color.Blue
            )
            Spacer(Modifier.width(10.dp))

            Image(
                painter = rememberAsyncImagePainter(
                    ImageRequest.Builder(LocalContext.current)
                        .data(data = alumno.image)
                        .apply(block = fun ImageRequest.Builder.() {
                            crossfade(true)
                        })
                        .build()
                ),
                contentDescription = "Alumno ${alumno.name}",
                modifier = Modifier
                    .size(100.dp)
                    .padding(end = 8.dp),
                contentScale = ContentScale.Fit
            )
            Spacer(Modifier.width(10.dp))

            Column (
                modifier = Modifier
                    .weight(1f)
            ){
                Text(
                    text = alumno.name,
                    fontWeight = FontWeight.Bold,       // 3. Pone el texto en negrita
                    fontSize = 16.sp
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Edad: ${alumno.age}  años",
                    fontSize = 12.sp
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Curso: ${alumno.course}",
                    fontSize = 14.sp
                )

            }

        }
    }
}