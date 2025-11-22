package com.anibalofice.megasena

import android.annotation.SuppressLint
import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.anibalofice.megasena.ui.theme.MegaSenaTheme
import java.util.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MegaSenaTheme {
                MainApp()
                }
            }
        }
    }

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun MainApp(){
    val context = LocalContext.current
    val preferences = PreferencesManager(context)
    val functions = FunctionManager()
    var result by remember { mutableStateOf(preferences.getData(PREFERENCES_KEY)) }
    var input by remember { mutableStateOf("") }
    var showCard by remember { mutableStateOf(false) }
    var showMainApp by remember { mutableStateOf(false) }

    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Box (
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center

        ){
            Column(

                verticalArrangement = Arrangement.spacedBy(30.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Boa Sorte!",
                    modifier = Modifier
                        .padding(bottom = 20.dp),
                    style = TextStyle(
                        color = MaterialTheme.colorScheme.onBackground,
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    TextField(
                        value = input,
                        label = {
                            Text(
                                text = "Digite um número de 6 a 15",
                                fontWeight = FontWeight.Bold
                            )
                        },
                        shape = ShapeDefaults.Medium,
                        colors = TextFieldDefaults.colors(
                            focusedIndicatorColor = Color.Transparent,   // remove a linha quando focado
                            unfocusedIndicatorColor = Color.Transparent, // remove a linha quando não focado
                            disabledIndicatorColor = Color.Transparent   // remove quando desativado
                        ),
                        maxLines = 1,
                        onValueChange = {newInput ->
                            input = functions.validateInput(newInput)
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Done
                        )
                    )

                }
                Button(
                    onClick = {
                        val numberIsValid = functions.validateTextField(input)
                        if(!numberIsValid){
                            Toast.makeText(context,"Digite um número entre 6 e 15!",
                                Toast.LENGTH_LONG
                            ).show()
                            return@Button
                        }
                        result = functions.numberGenerator(input.toInt())
                        showCard = !showCard

                        preferences.saveData(PREFERENCES_KEY, result)
                    },
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        text = "Gerar Números"
                    )
                }
                TextButton(
                    onClick = {
                        showCard = !showCard
                    }
                ) {
                    Text(
                        text = "Ultima Aposta"
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            // Exibir Card se showCard for verdadeiro
            if (showCard) {
                Card(
                    modifier = Modifier
                        .size(width = 280.dp, height = 300.dp),
                    elevation = CardDefaults.cardElevation(8.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(60.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Resultado",
                            style = TextStyle(
                                fontWeight = FontWeight.Bold,
                                fontSize = 30.sp
                            )
                        )

                        Text(
                            text = result,
                            style = TextStyle(
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp
                            )
                        )

                        Row (
                            modifier = Modifier.fillMaxSize(),
                            horizontalArrangement = Arrangement.End,
                            verticalAlignment = Alignment.Bottom
                        ){
                            Button(
                                onClick = {
                                    showCard = false
                                    showMainApp = true
                                }
                            ) {
                                Text("Fechar")
                            }
                        }
                    }
                }
            }

            // Quando o Card for fechado, exibe o MainApp
            if (showMainApp) {
                MainApp()
            }
        }
    }

}
const val PREFERENCES_KEY = "key_megasena"


@Preview(showBackground = true)
@Composable
fun HomePreview() {
    MegaSenaTheme {
        MainApp()
    }
}