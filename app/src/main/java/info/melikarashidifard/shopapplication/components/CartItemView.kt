package info.melikarashidifard.shopapplication.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import info.melikarashidifard.shopapplication.data.local.db.entities.CartEntity

import androidx.compose.ui.res.painterResource
import info.melikarashidifard.shopapplication.R


@Composable
fun CartItemView(
    modifier: Modifier = Modifier,
    cartItem: CartEntity,
    onIncrease: (CartEntity) -> Unit,
    onDecrease: (CartEntity) -> Unit,
    onRemove: (CartEntity) -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (cartItem.images != 0) {
                Image(
                    painter = painterResource(id = cartItem.images),
                    contentDescription = cartItem.title,
                    modifier = Modifier.size(80.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = cartItem.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )

                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (cartItem.price.isNotEmpty()) {
                        Text(
                            text = cartItem.price + "T",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                            textDecoration = TextDecoration.LineThrough
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                    Text(
                        text = "${cartItem.actualprice.toInt() * cartItem.quantity}T", // قیمت کل
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = {
                        if (cartItem.quantity > 1) onDecrease(cartItem)
                    }) {
                        Icon(
                            painter = painterResource(id = R.drawable.remove_24dp_1f1f1f_fill0_wght400_grad0_opsz24),
                            contentDescription = "کاهش تعداد"
                        )
                    }

                    Text(text = cartItem.quantity.toString(), fontSize = 16.sp)

                    IconButton(onClick = { onIncrease(cartItem) }) {
                        Icon(Icons.Default.Add, contentDescription = "افزایش تعداد")
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    IconButton(onClick = { onRemove(cartItem) }) {
                        Icon(Icons.Default.Delete, contentDescription = "حذف محصول")
                    }
                }
            }
        }
    }
}
