package info.melikarashidifard.shopapplication.pages

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import info.melikarashidifard.shopapplication.model.UserModel

@Composable
fun ProfilePage(modifier: Modifier = Modifier) {
    val auth = Firebase.auth
    val fireStore = Firebase.firestore
    val currentUser = auth.currentUser

    var userModel by remember { mutableStateOf<UserModel?>(null) }

    // گرفتن اطلاعات کاربر از Firestore
    LaunchedEffect(currentUser?.uid) {
        currentUser?.uid?.let { uid ->
            fireStore.collection("users").document(uid).get()
                .addOnSuccessListener { doc ->
                    val user = doc.toObject(UserModel::class.java)
                    userModel = user
                }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        if (userModel != null) {
            Text(
                text = "پروفایل کاربر",
                textAlign = TextAlign.End,
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "نام: ${userModel!!.name}",
                textAlign = TextAlign.End,)
            Text(text = "ایمیل: ${userModel!!.email}",
                textAlign = TextAlign.End,)
            Text(text = "شناسه کاربری: ${userModel!!.uid}",
                textAlign = TextAlign.End,)
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = {
                auth.signOut()
            },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color((0xFFFCAA95)),
                    contentColor = Color.White
            )
            )
            {
                Text(text = "خروج از حساب")
            }
        } else {
            Text(text = "در حال بارگذاری اطلاعات کاربر...")
        }
    }
}
