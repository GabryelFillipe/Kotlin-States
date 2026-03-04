package com.example.kotlinstates

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.materialIcon
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kotlinstates.ui.theme.BetaniaRegularFont
import com.example.kotlinstates.ui.theme.KotlinStatesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinStatesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    //  BasicComponentsScreen(modifier = Modifier.padding(innerPadding))
                    TesteStatesScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun BasicComponentsScreen(modifier: Modifier = Modifier) {

    Column(
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = modifier
            .fillMaxSize()
            .background(Color(148, 213, 227, 255))
            .padding(horizontal = 16.dp)
    ) {
        Text(
            text = "Aulas android",
            fontFamily = FontFamily.Cursive,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .border(BorderStroke(1.dp, Color(112, 80, 255, 255)))
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            color = Color(107, 74, 255, 255),
            textAlign = TextAlign.End,
            letterSpacing = 4.sp
        )
        Text(
            text = "Com JetPack Compose",
            fontSize = 24.sp,
            fontFamily = BetaniaRegularFont,
            modifier = Modifier
                .fillMaxWidth()
                .border(BorderStroke(1.dp, Color(107, 0, 102, 255))),
            color = Color(191, 22, 229, 255),
            textAlign = TextAlign.Center
        )

    }

}

@Composable
fun AndroidEnemy(modifier: Modifier = Modifier, color: Color) {
    Image(
        modifier = modifier,
        painter = painterResource(R.drawable.ic_launcher_foreground),
        colorFilter = ColorFilter.tint(color = Color.Red),
        contentDescription = "Android Enemy"
    )
}


@Composable
fun TesteStatesScreen(modifier: Modifier = Modifier) {

    var backgroundColor by remember {
        mutableStateOf(Color(148, 213, 227, 255))
    }

    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {



        var nome by remember {
            mutableStateOf("")
        }

        var idade by remember {
            mutableStateOf("")
        }

        var email by remember {
            mutableStateOf("")
        }

        var check by remember {
            mutableStateOf(value = false)
        }

        var checks by remember {
            mutableStateOf(value = false)
        }
        var texto by remember {

            mutableStateOf("desmarcado")
        }

        if (check == true){
            texto = "Marcado"
        } else {
            texto = "desmarcado"
        }

        var ios by remember {
            mutableStateOf(false)
        }

        var android by remember {
            mutableStateOf(false)
        }

        var windows by remember {
            mutableStateOf(false)
        }

        var sOperacional by remember {
            mutableStateOf( "")
        }
        var verdade = false

        if (sOperacional == "wPhone"){
            verdade = true
        }



        TextField(
            value = nome,
            readOnly = verdade,
            onValueChange = { novoValor ->
                nome = novoValor
            },
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Characters),
            placeholder = {
                Text("Digite seu nome")
            },
            label = {
                Text("Digite seu nome")
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Person icon",
                    tint = Color(43, 43, 101, 255)
                )


            },
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.Done,
                    contentDescription = "Person icon",
                    tint = Color(43, 43, 101, 255)
                )
            },
            shape = RoundedCornerShape(topStart = 20.dp, bottomEnd = 20.dp)



        )
//        Spacer(modifier = Modifier.height(24.dp))
        TextField(
            value = idade,
            onValueChange = { novoValor ->
                idade = novoValor
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
//            label = {
//                Text("Digite sua idade")
//            },
            placeholder = {
                Text("Digite seu nome")
            },
            colors = TextFieldDefaults.colors(
                focusedTextColor = Color(255, 45, 66),
                unfocusedTextColor = Color(45, 255, 40),
                unfocusedPlaceholderColor = Color(0, 0, 255),

            ),
            shape = RoundedCornerShape(topStart = 20.dp, bottomEnd = 20.dp)
        )

        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text("Email")
            },
            placeholder = {
                Text("Email")
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color(255, 45, 66),
                unfocusedTextColor = Color(45, 255, 40),
                unfocusedPlaceholderColor = Color(0, 0, 255),
                focusedBorderColor = Color(57, 9, 143, 255),
                unfocusedBorderColor = Color(255, 87, 34, 255)
            )
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Checkbox(
                checked = check,
                onCheckedChange = { check = it },
                colors = CheckboxDefaults.colors(
                    checkedColor = Color.Green,
                    uncheckedColor = Color.Red
                )
            )
            Text(texto)
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Checkbox(
                checked = checks,
                onCheckedChange = { checks = it },
                colors = CheckboxDefaults.colors(
                    checkedColor = Color.Green,
                    uncheckedColor = Color.Red
                )
            )
            Text("abrobinha")
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            RadioButton(
                selected = sOperacional == "ios",
                onClick = { sOperacional = "ios" }
            )
        Text("Android")
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            RadioButton(
                selected = sOperacional == "android",
                onClick = { sOperacional = "android" }
            )
            Text("IOS")
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            RadioButton(
                selected = sOperacional == "wPhone",
                onClick = { sOperacional = "wPhone" }
            )
            Text("Windows phone")
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceAround,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(
                onClick = {
                    backgroundColor = Color(148, 85, 220, 233)
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0,255,178),
                    contentColor = Color(0,0,0)
                ),
                border = BorderStroke(4.dp, Color(255,0,100)),
                shape = RoundedCornerShape(topEnd = 20.dp, bottomStart = 20.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Build,
                    contentDescription = "",

                )
                Spacer(modifier = Modifier.width(8.dp))

                Text("Clique aqui")
            }
            OutlinedButton(
                onClick = {
                    backgroundColor = Color(44,99,55,66)
                },

                border = BorderStroke(4.dp, Color(255,0,100)),
                shape = RoundedCornerShape(topEnd = 20.dp, bottomStart = 20.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Clear,
                    contentDescription = "",

                    )
                Spacer(modifier = Modifier.width(8.dp))

                Text("Clique aqui")
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            var favoritado by remember {
                mutableStateOf(false)
            }

            if (favoritado){
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "",
                    modifier = Modifier.clickable{
                        favoritado = false
                    }
                )
            } else {
                Icon(
                    imageVector = Icons.Default.FavoriteBorder,
                    contentDescription = "",
                    modifier = Modifier.clickable{
                        favoritado = true
                    }
                )
            }
        }
    }
}