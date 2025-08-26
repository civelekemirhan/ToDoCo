package com.example.todoco.feature.ui.auth.register

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.todoco.R
import com.example.todoco.common.util.Constants.screenHeight
import com.example.todoco.common.util.Constants.screenWidth
import com.example.todoco.feature.component.CustomButton
import com.example.todoco.feature.component.CustomDropdownField
import com.example.todoco.feature.component.CustomTextField
import com.example.todoco.feature.model.GenderType
import com.example.todoco.ui.theme.authBack

@Composable
fun RegisterScreen(onNavigateToLogin: () -> Unit) {

    val registerVM = hiltViewModel<RegisterViewModel>()
    val registerState by registerVM.registerState.collectAsState()
    val registerResult by registerVM.registerResult.collectAsState()
    val context = LocalContext.current

    if (registerResult is RegisterResult.Error) {
        Toast.makeText(
            context,
            (registerResult as RegisterResult.Error).message,
            Toast.LENGTH_SHORT
        ).show()
        registerVM.setIdle()
    }
    if (registerResult is RegisterResult.Success) {
        Toast.makeText(
            context,
            "Kayıt Başarılı",
            Toast.LENGTH_SHORT
        ).show()
        registerVM.setIdle()
        onNavigateToLogin()
    }

    Scaffold{
        Column(
            modifier = Modifier
                .padding(it)
                .fillMaxSize()
                .background(Color.White),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {

                    Text(text = "KAYIT OL", fontSize = 35.sp, fontWeight = FontWeight.Black,color = Color.Black)
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(0.8f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    CustomTextField("Username", true, registerState.username) {
                        registerVM.onEvent(RegisterEvent.UsernameChanged(it))
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    CustomTextField("Password", true, registerState.password) {
                        registerVM.onEvent(RegisterEvent.PasswordChanged(it))
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    CustomTextField("Confirm Password", true, registerState.confirmPassword) {
                        registerVM.onEvent(RegisterEvent.ConfirmPasswordChanged(it))
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    CustomTextField("First Name", true, registerState.firstName) {
                        registerVM.onEvent(RegisterEvent.FirstNameChanged(it))
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    CustomTextField("Last Name", true, registerState.lastName) {
                        registerVM.onEvent(RegisterEvent.LastNameChanged(it))
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    CustomDropdownField(
                        textFieldHeader = "Gender",
                        options = GenderType.entries.map { it.name },
                        selectedOption = registerState.genderType.name,
                        onOptionSelected = {
                            val selectedGender = GenderType.valueOf(it)
                            registerVM.onEvent(RegisterEvent.GenderTypeChanged(selectedGender))
                        }
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(0.7f),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CustomButton("Kayıt Ol") {
                            registerVM.onEvent(RegisterEvent.Register)
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    if (registerResult is RegisterResult.Loading) {
                        CircularProgressIndicator(
                            modifier = Modifier.align(Alignment.CenterHorizontally)
                        )
                    }
                }
            }
        }
    }
}

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun PreviewRegisterScreen() {
    RegisterScreen(onNavigateToLogin = {})
}
