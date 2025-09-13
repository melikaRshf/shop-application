package info.melikarashidifard.shopapplication.pages

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import info.melikarashidifard.shopapplication.GlobalNavigation
import info.melikarashidifard.shopapplication.components.CartItemView
import info.melikarashidifard.shopapplication.data.local.db.entities.CartEntity
import info.melikarashidifard.shopapplication.viewmodel.ProductViewModel

@Composable
fun CartPage(
    modifier: Modifier = Modifier,
    viewModel: ProductViewModel = hiltViewModel()
) {
    val cartItems by viewModel.cartItems.collectAsState()
    val totalPrice = cartItems.sumOf { it.actualprice.toInt() * it.quantity }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 50.dp, start = 20.dp, end = 20.dp, bottom = 20.dp),
        horizontalAlignment = Alignment.End
    ) {
        if (cartItems.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = "سبد خرید خالی است")
            }
        } else {
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(cartItems) { item ->
                    CartItemView(
                        cartItem = item,
                        onIncrease = {
                            val updated = item.copy(quantity = item.quantity + 1)
                            viewModel.updateProduct(updated)
                        },
                        onDecrease = {
                            if (item.quantity > 1) {
                                val updated = item.copy(quantity = item.quantity - 1)
                                viewModel.updateProduct(updated)
                            }
                        },
                        onRemove = {
                            viewModel.removeProduct(item)
                        }
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "جمع کل: $totalPrice T",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        modifier = Modifier.fillMaxWidth(),
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Button(
                            onClick = { GlobalNavigation.navController.navigate("checkout") },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFFCAA95),
                                contentColor = Color.White
                            )
                        ) {
                            Text(text = "تکمیل خرید")
                        }

                        Button(
                            onClick = { viewModel.clearCart() },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFFCAA95),
                                contentColor = Color.White
                            )
                        ) {
                            Text(text = "پاک کردن کل سبد خرید")
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))
                }
            }

            }
        }

}


