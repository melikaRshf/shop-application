package info.melikarashidifard.shopapplication.pages

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import info.melikarashidifard.shopapplication.components.BannerView
import info.melikarashidifard.shopapplication.components.CategoriesView
import info.melikarashidifard.shopapplication.components.HeaderView

@Composable
fun HomePage(modifier: Modifier = Modifier){
     Column(
         modifier = Modifier.fillMaxSize()
             .padding(top = 50.dp, start = 20.dp, end = 20.dp, bottom = 20.dp)
     ) {
         HeaderView(modifier)
         Spacer(modifier = Modifier.height(10.dp))
         BannerView(modifier)
         Text(text = "دسته بندی", style = TextStyle(
             fontSize = 22.sp,
             fontWeight = FontWeight.Bold,
             textAlign = TextAlign.End
         ))
         Spacer(modifier = Modifier.height(10.dp))
         CategoriesView()


     }
}