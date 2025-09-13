package info.melikarashidifard.shopapplication.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import info.melikarashidifard.shopapplication.AppUtil
import info.melikarashidifard.shopapplication.GlobalNavigation
import info.melikarashidifard.shopapplication.model.ProductModel

@Composable
fun ProductItemView(modifier: Modifier, product: ProductModel) {
var context= LocalContext.current
Card(
    modifier = modifier
        .padding(8.dp)
        .clickable {
            GlobalNavigation.navController.navigate("product-details/"+product.id)
        },
    shape = RoundedCornerShape(12.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    elevation = CardDefaults.cardElevation(8.dp)
) {
    Column (
        modifier = Modifier.padding(12.dp)

    ){
        if (product.image.isNotEmpty()) {
            Image(
                painter = painterResource(id = product.image[0]),
                contentDescription = product.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
            )

        }
        Text(
            text = product.title,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(8.dp)

        )
        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text =product.price+"T",
                fontSize = 14.sp,
                style = TextStyle(textDirection = TextDirection.Rtl,
                    textDecoration = TextDecoration.LineThrough),

                )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text =product.actualprice+"T",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                style = TextStyle(textDirection = TextDirection.Rtl)
            )
            Spacer(modifier = Modifier.weight(1f))
            IconButton(onClick = {
                AppUtil.addToCart(context, product)
            }) {
                Icon(imageVector = Icons.Default.ShoppingCart, contentDescription = "ShoppingCart")
            }

        }
    }

}
}
