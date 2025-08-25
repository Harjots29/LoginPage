package com.training.loginpage

import android.R.attr.name
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle.Companion.Italic
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign.Companion.Center
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContentProviderCompat.requireContext
import com.training.loginpage.ui.theme.LoginPageTheme
import java.util.jar.Attributes

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoginPageTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    Login()
                }
            }
        }
    }
}

@Composable
fun Login() {
    val context = LocalContext.current

    var name by remember { mutableStateOf("") }
    var nameError by remember { mutableStateOf<String?>(null) }
    var email by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf<String?>(null) }
    var password by remember { mutableStateOf("") }
    var passwordError by remember { mutableStateOf<String?>(null) }
    var passwordVisible by remember { mutableStateOf(false) }

    Box(modifier = Modifier
        .fillMaxSize()
        .padding(18.dp)){
        Column(modifier = Modifier.fillMaxSize(),
            horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
            verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center) {
            Spacer(modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 30.dp))

            Row (modifier = Modifier
                .fillMaxWidth()
                .padding(30.dp)
                .background(Color.LightGray)){

                Text("Login",
                    modifier = Modifier
                        .padding(10.dp)
                        .fillMaxWidth(),
                    fontSize = 50.sp,
                    fontWeight = Bold,
                    fontStyle = Italic,
                    textAlign = Center)
            }
            Spacer(modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 50.dp))

            Column (modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
                .fillMaxHeight()){
                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        nameError = null },
                    label = { Text("Enter Your Name") },
                    placeholder = {Text("Type here...")},
                    isError = emailError != null,
                    modifier = Modifier.fillMaxWidth()
                )
                if (nameError != null) {
                    Text(
                        text = nameError ?: "",
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(start = 16.dp)
                    )
                }

                Spacer(modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp))

                OutlinedTextField(
                    value = email,
                    onValueChange = {
                        email = it
                        emailError = null},
                    label = { Text("Enter Your Email") },
                    placeholder = {Text("Type here...")},
                    isError = emailError != null,
                    modifier = Modifier.fillMaxWidth()
                )
                if (emailError != null) {
                    Text(
                        text = emailError ?: "",
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(start = 16.dp)
                    )
                }

                Spacer(modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp))

                OutlinedTextField(
                    value = password,
                    onValueChange = {password = it
                                    passwordError = null},
                    label = { Text("Enter Your Password") },
                    placeholder = {Text("Type here...")},
                    isError = passwordError != null,
                    singleLine = true,
                    visualTransformation = if (passwordVisible) VisualTransformation.None
                    else PasswordVisualTransformation(),
                    trailingIcon = {
                        val iconText =
                            if (passwordVisible)"Hide" else "Show"
                        TextButton(onClick = {passwordVisible = !passwordVisible}) {
                            Text(text = iconText)
                        }
                    } ,
                    modifier = Modifier.fillMaxWidth()
                )
                if (passwordError != null) {
                    Text(
                        text = passwordError ?: "",
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(start = 16.dp)
                    )
                }

                Spacer(modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 40.dp))

                Button(modifier = Modifier
                    .width(100.dp)
                    .align(androidx.compose.ui.Alignment.CenterHorizontally),
                    onClick = {
                        var valid = true

                        if (name.isBlank()) {
                            nameError = "Name is required"
                            valid = false
                        }
                        if (email.isBlank()) {
                            emailError = "Email is required"
                            valid = false
                        }else if(!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()){
                            emailError = "Invalid email format"
                            valid = false
                        }
                        if (password.isBlank()) {
                            passwordError = "Password is required"
                            valid = false
                        }else if (password.length < 6) {
                            passwordError = "Password must be at least 6 characters"
                            valid = false
                        }
                        if (valid) {
                            Toast.makeText(context, "Login Successful",
                                Toast.LENGTH_SHORT).show()                        }
                    })
                {
                    Text(text = "Login")
                }
            }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LoginPageTheme {
        Login()
    }
}