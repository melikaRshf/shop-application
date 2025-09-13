package info.melikarashidifard.shopapplication.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import info.melikarashidifard.shopapplication.AppUtil
import info.melikarashidifard.shopapplication.R
import info.melikarashidifard.shopapplication.data.local.db.entities.CartEntity

import info.melikarashidifard.shopapplication.model.ProductModel
import info.melikarashidifard.shopapplication.viewmodel.ProductViewModel

@Composable
fun ProductDetailsPage(modifier: Modifier = Modifier,productId: String){
    val viewModel: ProductViewModel = hiltViewModel()



    var product by remember {
        mutableStateOf(ProductModel())
    }
    var isFavorite by remember {
        mutableStateOf(AppUtil.isFavorite(product)
        ) }


    var context = LocalContext.current

    LaunchedEffect(productId) {
        val products = getAllFakeProducts()
        val found = products.find { it.id == productId }
        if (found != null) {
            product = found
        }
    }
    Column(
        modifier = modifier.fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(text = product.title,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            modifier = Modifier.padding(8.dp),
            textAlign = TextAlign.Start,
            style = TextStyle(textDirection = TextDirection.Rtl)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Column {
            val statePager = rememberPagerState(0) {
                product.image.size
            }

                HorizontalPager(state = statePager,
                    pageSpacing = 24.dp) { page ->
                    Box(
                        Modifier
                            .fillMaxWidth()
                            .height(280.dp)
                            .padding(10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(product.image[page]),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(RoundedCornerShape(16.dp)),
                        )

                    }
                }


            PagerIndicators(statePager.currentPage, statePager.pageCount)

        }
        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = product.price + "T",
                fontSize = 16.sp,
                style = TextStyle(
                    textDirection = TextDirection.Rtl,
                    textDecoration = TextDecoration.LineThrough
                ),

                )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = product.actualprice + "T",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                style = TextStyle(textDirection = TextDirection.Rtl)
            )
            Spacer(modifier = Modifier.weight(1f))
            IconButton(onClick = {
                if (isFavorite) {
                    AppUtil.removeFromFavorite(product)
                } else {
                    AppUtil.addToFavorite(product)
                }
                isFavorite = !isFavorite
            }) {
                Icon(
                    imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    contentDescription = "Favorite"
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                val firstImage = product.image.firstOrNull() ?: R.drawable.pager1
                val cartItem = CartEntity(
                    title = product.title,
                    description = product.description,
                    price = product.price,
                    actualprice = product.actualprice,
                    category = product.category,
                    images = firstImage,
                    quantity = 1
                )
                viewModel.addProduct(cartItem)

            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFCAA95),
                contentColor = Color.White
            )
        ) {
            Text(text = "افزودن بر سبد خرید", fontSize = 16.sp)
        }



        Spacer(modifier = Modifier.height( 16.dp))

        Text(text = "اطلاعات محصول:",
            fontWeight = FontWeight.SemiBold,
            fontSize = 18.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = product.description,
            fontSize = 16.sp,
            style = TextStyle(textDirection = TextDirection.Rtl))


    }


    }


@Composable
fun PagerIndicators(currentPage: Int, count: Int){
    Row (
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ){
        repeat(count){index ->
            val color = if (index == currentPage) Color.White else Color.LightGray
            Box(
                Modifier
                    .padding(horizontal =4.dp, vertical = 5.dp)
                    .size(8.dp)
                    .background(color, shape = CircleShape)
            )
        }
    }
}
fun getAllFakeProducts(): List<ProductModel> {
    return getFakeProductsForCategory("لباس") +
            getFakeProductsForCategory("آشپزخانه") +
            getFakeProductsForCategory("الکترونیکی") +
            getFakeProductsForCategory("میوه و سبزیجات") +
            getFakeProductsForCategory("ورزشی")
}
