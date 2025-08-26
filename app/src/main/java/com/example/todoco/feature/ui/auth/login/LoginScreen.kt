package com.example.todoco.feature.ui.auth.login

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.todoco.R
import com.example.todoco.common.util.Constants.screenHeight
import com.example.todoco.common.util.Constants.screenWidth
import com.example.todoco.feature.component.CustomButton
import com.example.todoco.feature.component.CustomTextField
import com.example.todoco.feature.ui.auth.register.RegisterResult
import com.example.todoco.feature.ui.auth.register.RegisterViewModel
import com.example.todoco.ui.theme.authBack
import com.example.todoco.ui.theme.colorBrown

@Composable
fun LoginScreen(onNavigateToHome: () -> Unit, onNavigateToRegister: () -> Unit) {

    val loginVM = hiltViewModel<LoginViewModel>()
    val loginState by loginVM.loginState.collectAsState()
    val loginResult by loginVM.loginResult.collectAsState()
    val context = LocalContext.current

    if (loginResult is LoginResult.Error) {
        Toast.makeText(
            context,
            (loginResult as LoginResult.Error).message,
            Toast.LENGTH_SHORT
        ).show()
        loginVM.setIdle()
    }
    if (loginResult is LoginResult.Success) {
        Toast.makeText(
            context,
            "Giriş Başarılı",
            Toast.LENGTH_SHORT
        ).show()
        loginVM.setIdle()
        onNavigateToHome()
    }

    Scaffold {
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
                    Text(text = "GİRİŞ YAP", fontSize = 35.sp, fontWeight = FontWeight.Black,color=Color.Black)
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier=Modifier.fillMaxWidth(0.8f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    CustomTextField(textFieldHeader = "Username", isEnable = true, text =  loginState.username) {
                        loginVM.onEvent(LoginEvent.UsernameChanged(it))
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    CustomTextField(textFieldHeader = "Password", isEnable = true, text = loginState.password) {
                        loginVM.onEvent(LoginEvent.PasswordChanged(it))
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 10.dp),
                        horizontalArrangement = Arrangement.Start,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Switch(
                            checked = loginState.rememberMe,
                            onCheckedChange = { loginVM.onEvent(LoginEvent.RememberMeChanged(it)) },
                            colors = SwitchDefaults.colors(
                                checkedTrackColor = MaterialTheme.colorScheme.colorBrown,
                                checkedThumbColor = Color.White,
                                uncheckedTrackColor = Color.White,
                                uncheckedThumbColor = Color.Black,
                                checkedBorderColor = Color.Black,
                                uncheckedBorderColor = Color.Black
                            )
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Beni Hatırla",
                            fontSize = 14.sp,
                            color = Color.Black
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(0.7f),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CustomButton("Giriş Yap") {
                            loginVM.onEvent(LoginEvent.Login)
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Hesabın yok mu? ",
                            fontSize = 14.sp,
                            color =Color.Black
                        )
                        Text(
                            text = "Kayıt ol",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.colorBrown,
                            fontWeight = FontWeight.Bold,
                            textDecoration = TextDecoration.Underline,
                            modifier = Modifier.clickable {
                                onNavigateToRegister()
                            }
                        )
                    }
                }
            }

        }
    }


}


@Composable
@Preview(showBackground = true, showSystemUi = true)
fun PreviewLoginScreen() {

    LoginScreen(onNavigateToHome = {}, onNavigateToRegister = {})

}