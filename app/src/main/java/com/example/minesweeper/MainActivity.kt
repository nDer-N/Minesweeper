package com.example.minesweeper

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.minesweeper.ui.theme.MinesweeperTheme
import java.util.Random

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MinesweeperTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                    topBar = { TopAppBar(title = {Text("MineSweeper")}) }) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding).fillMaxSize(),
                        Mensaje = {Mensaje()}
                    )
                }
            }
        }
    }

    fun Mensaje(){
        Toast.makeText(this, "Type xie", Toast.LENGTH_SHORT).show()
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier, Mensaje: () -> Unit ) {
    var columnas = 7
    var filas = 11
    var estadoBotones = remember {
        List(filas * columnas) { mutableStateOf(true) }
    }
    var clicked = remember {
        mutableStateOf(0)
    }
    var minas = remember {
        List(filas * columnas) { mutableStateOf(asignaMina()) }
    }
    var verAlerta = remember {
        mutableStateOf(false)
    }

    var verWin= remember {
        mutableStateOf(false)
    }
    if(verAlerta.value){
        var num=clicked.value
        AlertDialog(onDismissRequest = {
            verAlerta.value = false
            estadoBotones.forEach { it.value = true }
            minas.forEach { it.value = asignaMina() }
            clicked.value=0
        }, title = { Text(text = "AAAAAAAAHHHHHH!!!!!!!!!!!!! ") }, text = { Text(text =
            "Encontraste una mina después de cavar {$num} agujeros")
        }, confirmButton = {
            Button(onClick = {
                verAlerta.value = false
                estadoBotones.forEach { it.value = true }
                minas.forEach { it.value = asignaMina() }
                clicked.value=0
            }) {
                Text(text = "Reiniciar juego")
            }
        })
    }

    if(verWin.value){
        var num = clicked.value
        AlertDialog(onDismissRequest = {
            verWin.value = false
        }, title = { Text(text = "LESGOOOOOOO ") }, text = { Text(text =
            "Cavaste {$num} huecos sin encontrar una mina!!")
        }, confirmButton = {
            Button(onClick = {
                verWin.value = false
            }) {
                Text(text = "Continuar")
            }
        })
    }


    Column(modifier.fillMaxSize().padding(8.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally)
    {
            for (i in 0 until filas){
                Row(modifier=Modifier.fillMaxSize().weight(1f)){
                    for(j in 0 until columnas){
                        val index = i*columnas+j
                        Column(modifier = Modifier.fillMaxSize().weight(1f).padding(2.dp)){
                            Button(onClick = {
                                estadoBotones[index].value=false
                                if(!minas[index].value){

                                    clicked.value=clicked.value+1
                                    if(clicked.value%10==0) {
                                        verWin.value = true
                                    }

                                } else {
                                    verAlerta.value=true
                                }

                                },
                                shape = RectangleShape,
                                modifier = Modifier.fillMaxSize(),
                                enabled = estadoBotones[index].value
                            ){
                                Text(text = if (!estadoBotones[index].value && minas[index].value)
                                    "O" else "X",
                                    style = TextStyle(fontSize = 24.sp),
                                    color = if (!estadoBotones[index].value && minas[index].value) Color.Red else Color.Black)
                            }
                        }
                    }
                }
            }
    }
}

fun asignaMina(): Boolean{
    val numeroRandom = Random().nextInt(10)
    return (numeroRandom > 7)
}


@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MinesweeperTheme {
        Scaffold(modifier = Modifier.fillMaxSize(),
            topBar = { TopAppBar(title = {Text("MineSweeper")}) }) { innerPadding ->
            Greeting(
                name = "Android",
                modifier = Modifier.padding(innerPadding).fillMaxSize(),
                Mensaje = {}
            )
        }
    }
}