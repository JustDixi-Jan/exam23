package com.example.exam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.exam.ui.theme.ExamTheme

sealed class Screen {
    object SignIn: Screen()
    object SignUp: Screen()
    object Main: Screen()
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExamTheme {
                var currentScreen by remember { mutableStateOf<Screen>(Screen.SignIn) }

                when (currentScreen) {
                    Screen.SignIn -> CinemaSignin(
                        modifier = Modifier,
                        onNavigateToSignUp = { currentScreen = Screen.SignUp},
                        onNavigateToMain = {currentScreen = Screen.Main}
                    )
                    Screen.SignUp -> CinemaSignup(
                        modifier = Modifier,
                        onNavigateToSignIn = { currentScreen = Screen.SignIn}
                    )
                    Screen.Main -> CinemaMain(
                        modifier = Modifier,
                        onNavigateToSignIn = { currentScreen = Screen.SignIn}
                    )
                }
            }
        }
    }
}

@Composable
fun CinemaSignin(
    modifier: Modifier = Modifier,
    onNavigateToSignUp: () -> Unit,
    onNavigateToMain: () -> Unit
) {
    val logo = painterResource(R.drawable.logo)

    var input by remember { mutableStateOf("") }
    var input2 by remember { mutableStateOf("") }

    Box(modifier = modifier
        .wrapContentSize(Alignment.Center)
        .fillMaxSize()
        .background(Color(0xFF332973)),
        contentAlignment = Alignment.Center) {
        Column(
            modifier = modifier,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = logo,
                contentDescription = null,
                modifier = modifier
                    .size(179.dp, 95.dp)

            )

            Text(
                text = "WorldCinema",
                modifier = modifier,
                fontSize = 32.sp,
                color = Color(0xFFEF3A01),
                fontWeight = FontWeight(600)
            )
            Spacer(modifier = modifier.height(100.dp))
            OutlinedTextField(
                value = input,
                onValueChange = {input = it},
                shape = RoundedCornerShape(4.dp),
                modifier = modifier
                    .size(344.dp, 50.dp),
                placeholder = { Text("E-mail")},
            )
            Spacer(modifier = modifier.height(15.dp))

            OutlinedTextField(
                value = input2,
                onValueChange = { input2 = it},
                shape = RoundedCornerShape(4.dp),
                modifier = modifier
                    .size(344.dp, 50.dp),
                placeholder = { Text("Пароль")}
            )
            Spacer(modifier = modifier.height(170.dp))
            Button(
                onClick = onNavigateToMain,
                shape = RoundedCornerShape(4.dp),
                modifier = modifier
                    .size(343.dp, 44.dp),
                colors = ButtonDefaults.buttonColors(Color(0xFFEF3A01)),
                ) {
                Text("Войти", color = Color.White)
            }
            Spacer(modifier = modifier.height(10.dp))
            Button(
                onClick = onNavigateToSignUp,
                shape = RoundedCornerShape(4.dp),
                modifier = modifier
                    .size(343.dp, 44.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, Color.Transparent),
            ) {
                Text("Регистрация", color = Color(0xFFEF3A01))
            }
        }
    }

}

@Composable
fun CinemaSignup(modifier: Modifier = Modifier, onNavigateToSignIn: () -> Unit) {
    var input by remember { mutableStateOf("") }
    var input2 by remember { mutableStateOf("") }
    var input3 by remember { mutableStateOf("") }
    var input4 by remember { mutableStateOf("") }
    var input5 by remember { mutableStateOf("") }

    val logo = painterResource(R.drawable.logo)

    Box(modifier = modifier
        .wrapContentSize(Alignment.Center)
        .fillMaxSize()
        .background(Color(0xFF332973)),
        contentAlignment = Alignment.Center) {
        Column(
            modifier = modifier,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = logo,
                contentDescription = null,
                modifier = modifier
                    .size(179.dp, 95.dp)

            )

            Text(
                text = "WorldCinema",
                modifier = modifier,
                fontSize = 32.sp,
                color = Color(0xFFEF3A01),
                fontWeight = FontWeight(600)
            )
            Spacer(modifier = modifier.height(30.dp))
            OutlinedTextField(
                value = input,
                onValueChange = { input = it},
                shape = RoundedCornerShape(4.dp),
                modifier = modifier
                    .size(344.dp, 50.dp),
                placeholder = { Text("Имя")},
            )
            Spacer(modifier = modifier.height(15.dp))
            OutlinedTextField(
                value = input2,
                onValueChange = { input2 = it},
                shape = RoundedCornerShape(4.dp),
                modifier = modifier
                    .size(344.dp, 50.dp),
                placeholder = { Text("Фамилия")},
            )
            Spacer(modifier = modifier.height(15.dp))
            OutlinedTextField(
                value = input3,
                onValueChange = { input3 = it},
                shape = RoundedCornerShape(4.dp),
                modifier = modifier
                    .size(344.dp, 50.dp),
                placeholder = { Text("E-mail")},
            )
            Spacer(modifier = modifier.height(15.dp))

            OutlinedTextField(
                value = input4,
                onValueChange = { input4 = it},
                shape = RoundedCornerShape(4.dp),
                modifier = modifier
                    .size(344.dp, 50.dp),
                placeholder = { Text("Пароль")}
            )
            Spacer(modifier = modifier.height(15.dp))
            OutlinedTextField(
                value = input5,
                onValueChange = {input5 = it},
                shape = RoundedCornerShape(4.dp),
                modifier = modifier
                    .size(344.dp, 50.dp),
                placeholder = { Text("Повторите пароль")},
            )
            Spacer(modifier = modifier.height(100.dp))
            Button(
                onClick = {},
                shape = RoundedCornerShape(4.dp),
                modifier = modifier
                    .size(343.dp, 44.dp),
                colors = ButtonDefaults.buttonColors(Color(0xFFEF3A01)),
            ) {
                Text("Зарегистрироваться", color = Color.White)
            }
            Spacer(modifier = modifier.height(10.dp))
            Button(
                onClick = onNavigateToSignIn,
                shape = RoundedCornerShape(4.dp),
                modifier = modifier
                    .size(343.dp, 44.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, Color.Transparent),
            ) {
                Text("У меня уже есть аккаунт", color = Color(0xFFEF3A01))
            }
        }
    }

}

@Composable
fun CinemaMain(modifier: Modifier = Modifier, onNavigateToSignIn: () -> Unit) {

    Box(modifier = modifier
        .wrapContentSize(Alignment.Center)
        .fillMaxSize()
        .background(Color(0xFF332973)),) {
        Column(
            modifier = modifier,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(modifier = modifier) {
                val image = painterResource(R.drawable.image_1)
                val image2 = painterResource(R.drawable.image_2)
                var image3 = painterResource(R.drawable.mag_1)

                Image(
                    painter = image,
                    contentDescription = null,
                    modifier = modifier
                        .size(445.dp, 430.dp)
                        .absoluteOffset(0.dp, -10.dp)
                )
                Image(
                    painter = image2,
                    contentDescription = null,
                    modifier = modifier
                        .size(445.dp, 430.dp)
                        .absoluteOffset(0.dp, -10.dp)
                )
                Image(
                    painter = image3,
                    contentDescription = null,
                    modifier = modifier
                        .size(240.dp, 98.36.dp)
                        .absoluteOffset(70.dp, 90.dp)
                )
            }

            Button(onClick = onNavigateToSignIn,
                modifier = modifier
                    .size(134.dp, 44.dp)
                    .absoluteOffset(0.dp, -150.dp),
                shape = RoundedCornerShape(4.dp),
                colors = ButtonDefaults.buttonColors(Color(0xFFEF3A01))) {
                Text("Смотреть", color=Color.White)
            }
        }
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ExamTheme {
        CinemaMain(modifier = Modifier, {})
    }
}