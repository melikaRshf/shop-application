package info.melikarashidifard.shopapplication.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import info.melikarashidifard.shopapplication.GlobalNavigation
import info.melikarashidifard.shopapplication.R
import info.melikarashidifard.shopapplication.model.CategoryModel

@Composable
fun CategoriesView(modifier: Modifier = Modifier){

    val categories = listOf(
        CategoryModel("1", "لباس", R.drawable.cld),
        CategoryModel("2", "آشپزخانه", R.drawable.kit),
        CategoryModel("3", "الکترونیکی", R.drawable.smart),
        CategoryModel("4", "میوه و سبزیجات", R.drawable.veg),
        CategoryModel("5", "ورزشی", R.drawable.sport)


    )
    LazyRow (
        horizontalArrangement = Arrangement.spacedBy(20.dp),
    ){
        items(categories.size){ item->
            val category = categories[item]
           CategoryItem(category = category)
        }

    }
}
@Composable
fun CategoryItem(category: CategoryModel){

   Card (
       modifier = Modifier.size(120.dp)
           .clickable {
               GlobalNavigation.navController.navigate("categore-products/"+category.name)
           },
       shape = RoundedCornerShape(12.dp),
       elevation = CardDefaults.cardElevation(4.dp),
       colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
   ){
       Column (
           horizontalAlignment = Alignment.CenterHorizontally,
           verticalArrangement = Arrangement.Center,
           modifier = Modifier.fillMaxSize()

       ){
           Image(painter = painterResource(id = category.image),
               contentDescription = category.name,
               modifier = Modifier.size(80.dp))
           Spacer(modifier = Modifier.height(8.dp))
           Text(text = category.name, textAlign = TextAlign.Center)

       }
   }

}