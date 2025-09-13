package info.melikarashidifard.shopapplication.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import info.melikarashidifard.shopapplication.R

@Composable
fun BannerView(modifier: Modifier = Modifier){
    StatePager()
}
@Composable
fun StatePager(){
    val statePager = rememberPagerState { 2 }
    val images = listOf(
        R.drawable.pager1,
        R.drawable.pager2,
    )
    Column {

        HorizontalPager(state = statePager) {
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .padding(10.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(images[it]),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(16.dp)),
                    contentScale = ContentScale.Crop
                )

            }
        }
        PagerIndicators(statePager.currentPage, statePager.pageCount)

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