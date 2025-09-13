package info.melikarashidifard.shopapplication.screen

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import info.melikarashidifard.shopapplication.AppUtil
import info.melikarashidifard.shopapplication.R
import info.melikarashidifard.shopapplication.viewmodel.AuthViewModel

@Composable
fun LoginScreen (modifier: Modifier = Modifier,
                 navController: NavController,
                 authViewModel: AuthViewModel = viewModel()
) {
    var email by remember {
        mutableStateOf("")
    }
    var password by remember {
        mutableStateOf("")
    }

    var isLoading by remember {
        mutableStateOf(false)
    }


    val context = LocalContext.current


    Column (
        modifier = modifier.fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    ){
        Text(
            " \uD83D\uDC4Bسلام ",
            modifier = Modifier.fillMaxWidth(),
            style = TextStyle(
                fontSize = 30.sp,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.End

            )
        )
        Spacer(modifier= Modifier.height(10.dp))
        Text(
            "ورود به حساب کاربری ",
            modifier = Modifier.fillMaxWidth(),
            style = TextStyle(
                fontSize = 30.sp,
                textAlign = TextAlign.End

            )
        )
        Spacer(modifier= Modifier.height(20.dp))
        Image(
            painter = painterResource(id = R.drawable.signup_banner),
            contentDescription = "Signup_Banner",
            modifier = Modifier.fillMaxWidth()
                .height(250.dp)

        )
        Spacer(modifier= Modifier.height(20.dp))
        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
            },
            label = {
                Text("Email adress")
            },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier= Modifier.height(20.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
            },
            label = {
                Text("Password")
            },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation()

        )
        Spacer(modifier= Modifier.height(10.dp))

        Button(onClick = {
            isLoading = true
            authViewModel.login(email ,password){success, errorMassage->
                if(success){
                    isLoading = false
                    navController.navigate("home"){
                        popUpTo("auth"){
                            inclusive = true
                        }
                    }
                }else{
                    isLoading = false
                    AppUtil.showToast(context, errorMassage?: "Something went wrong")
                }

            }
        },
            enabled = !isLoading,
            modifier = Modifier.fillMaxWidth()
                .height(60.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color((0xFFFCAA95)),
                contentColor = Color.White
            )

        ) {
            Text(
                text= if (isLoading)"درحال ورود" else "ورود",
                fontSize = 22.sp,
                fontWeight = FontWeight.SemiBold,

                )
        }



    }

}