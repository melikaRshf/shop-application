package info.melikarashidifard.shopapplication.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.NotificationCompat.Style
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.firestore
import info.melikarashidifard.shopapplication.data.local.FakeProducts
import info.melikarashidifard.shopapplication.model.ProductModel
import androidx.compose.foundation.lazy.items



@Composable
fun HeaderView(modifier: Modifier= Modifier){
    var name by remember {
        mutableStateOf("")
    }

    var searchText by remember { mutableStateOf("") }
    var searchResults by remember { mutableStateOf(listOf<ProductModel>()) }
    var showResults by remember { mutableStateOf(false) }


    Row (
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ){
        IconButton(onClick = {
            showResults = true
        }) {
            Icon(imageVector = Icons.Default.Search, contentDescription = "Search")
        }
        Column {
            Text(
                text = "خوش آمدید!",
                style = TextStyle(
                    fontSize = 20.sp,
                    textDirection = TextDirection.Rtl
                )
            )

        }

    }


    if (showResults) {
        // TextField برای جستجو
        androidx.compose.material3.TextField(
            value = searchText,
            onValueChange = {
                searchText = it
                // جستجو در محصولات Fake
                searchResults = if (it.isNotBlank())
                    FakeProducts.products.filter { p ->
                        p.title.contains(it, ignoreCase = true) ||
                                p.description.contains(it, ignoreCase = true)
                    }
                else
                    listOf()
            },
            placeholder = {

                Text(text = "جستجو کن...",
                    modifier = Modifier.fillMaxWidth(),
                    style = TextStyle(
                    textAlign = TextAlign.End
                )) },
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        )

        if (searchText.isNotBlank()) {
            if (searchResults.isEmpty()) {
                Text(
                    "چنین محصولی یافت نشد",
                    modifier = Modifier.padding(16.dp),
                    fontWeight = FontWeight.Medium
                )
            } else {
                LazyColumn {
                    items(searchResults) { product ->
                        ProductItemView(
                            modifier = Modifier.fillMaxWidth(),
                            product = product
                        )
                    }
                }
                
            }
        }
    }
}
