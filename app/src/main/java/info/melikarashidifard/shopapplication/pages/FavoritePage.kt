package info.melikarashidifard.shopapplication.pages

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import info.melikarashidifard.shopapplication.AppUtil
import info.melikarashidifard.shopapplication.components.ProductItemView

@Composable
fun FavoritePage(modifier: Modifier = Modifier) {

    val favorites = AppUtil.favoriteProducts   // ✅ اینجا باید favoriteProducts باشه، نه cartItems

    if (favorites.isEmpty()) {
        Text(
            text = "هیچ محصولی به علاقه‌مندی‌ها اضافه نشده است.",
            modifier = modifier.padding(16.dp)
        )
    } else {
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            items(favorites) { product ->
                ProductItemView(
                    modifier = Modifier.fillMaxWidth(),
                    product = product
                )
            }
        }
    }
}
