package com.example.lab5o

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.lab5o.ui.theme.Lab5oTheme
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import android.net.Uri
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.compose.ui.*
import android.content.Context
import android.provider.OpenableColumns
import androidx.compose.material.icons.filled.Delete
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext


//Data class con los atributos de las fotos
//Id tipo entero
//Uri tipo uri que apunta a una dirección
//name tipo String para cadenas de caracteres
data class Photo(val id: Int, val uri: Uri, val name: String)



//Mostrar la UI
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab5oTheme {
                PhotoGridApp()
            }
        }
    }
}

//Función principal Compose para generar/dibujar la UI
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhotoGridApp() {

    //Variables de Estado

    //Variable contexto, para obtener acceso a servicios del sistema
    val context = LocalContext.current

    //Variable photoList tipo lista mutable de objetos Photo
    var photoList by remember { mutableStateOf(listOf<Photo>()) }

    //Variable pickMedia tipo
    val pickMedia = rememberLauncherForActivityResult( //Llamamos la API para pedirle al sistema las fotos
        contract = ActivityResultContracts.PickVisualMedia(),//Especificamos que queremos
        onResult = { uri -> //Función anonima "cuando el sistema me devuelve un resultado ejecuto este código"
            if (uri != null) {//Si cancela llega null, de lo contrario llega su uri

                addPhoto(context, uri, photoList) { updatedList ->
                    photoList = updatedList //Se actualiza el estado de la lista
                }
            }
        }
    )



// Layout tipo Scafold para organizar la información en la pantalla
    Scaffold(
        topBar = {
            TopAppBar(
                colors = topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = {
                    //Fila para organizar el encabezado con titulo e imagen
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Galery")
                        //Mostrar imagen con AsyncImage
                        AsyncImage(
                            model = "https://altiplano.uvg.edu.gt/nosotros/img/png/Logo%20UVG-%20Colores.png",
                            contentDescription = "Logo UVG",
                            modifier = Modifier.size(40.dp)
                        )
                    }
                }
            )
        },

        //Boton flotante
        floatingActionButton = {
            FloatingActionButton(onClick = {

                //Acción al presionar el botón
                pickMedia.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                //indicamos la actividad a ejecutar al launcher

            }) {
                Icon(Icons.Default.Add, contentDescription = "Add")
                //Colocamos el simbolo + al boton
            }
        }

        //Contenido principal
    ) { innerPadding ->
        //Creamos la cuadricula
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .padding(innerPadding)// Espacio suficiente del topBar
                .fillMaxSize(),//Ajustamos atodo el margen
            contentPadding = PaddingValues(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(photoList) { photo -> //Items del lazyVerticalGrid
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    //Ajustar una foto a la celda
                    AsyncImage(
                        model = photo.uri,
                        contentDescription = photo.name,
                        modifier = Modifier.size(150.dp)//dp = desity-independent pixels
                    )
                    //configuración de cada fila
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(photo.name, fontSize = 12.sp)

                        //Boton para eliminar
                        IconButton(onClick = {
                            removePhoto(photo.id, photoList) { updatedList ->
                                photoList = updatedList
                            }
                        }) {
                            //Icono para el botón
                            Icon(Icons.Default.Delete, contentDescription = "Eliminar")
                        }
                    }
                }
            }

        }
    }
}






/* ---------- FUNCIONES AUXILIARES ---------- */
// Función normal, NO @Composable
//
fun addPhoto(context: Context, uri: Uri, photoList: List<Photo>, onUpdate: (List<Photo>) -> Unit) {
    //Crear un nuevo ID único
    val newId = if (photoList.isEmpty()) 1 else photoList.last().id + 1
    //Obtener el nombre real del archivo usando el contexto
    val name = getFileName(context, uri) // aquí ya puedes usar el context
    //context es el nombre real
    //uri es la dirección en el dispositico

    //crear new Foto
    val newPhoto = Photo(newId, uri, name) //crea un nuevo objeto foto
    onUpdate(photoList + newPhoto)//actualiza la lista
}




//Remover una foto de la lista
fun removePhoto(id: Int, photoList: List<Photo>, onUpdate: (List<Photo>) -> Unit) {
    onUpdate(photoList.filterNot { it.id == id })
}


fun getFileName(context: Context, uri: Uri): String {
    //Interprete entre la app y los datos
    //.query: ""Dame información sobre este archivo
    return context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)
       //?. Evitar nullpointerexception
        ?.use { cursor ->
            if (cursor.moveToFirst()) {
                //Nos movemos a la primera fila y si hay datos devolvemos el nombre si no solo foto
                cursor.getString(cursor.getColumnIndexOrThrow(OpenableColumns.DISPLAY_NAME))
                //obtinene el indice de la columna que le pedimos
                //getstring lee el contenido de esa columna en al fila actual
            } else {
                "Foto"
            }
        } ?: "Foto"
}







