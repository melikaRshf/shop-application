package info.melikarashidifard.shopapplication

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import info.melikarashidifard.shopapplication.pages.CategoryProductaPage
import info.melikarashidifard.shopapplication.pages.CheckoutPage
import info.melikarashidifard.shopapplication.pages.ProductDetailsPage
import info.melikarashidifard.shopapplication.screen.AuthScreen
import info.melikarashidifard.shopapplication.screen.HomeScreen
import info.melikarashidifard.shopapplication.screen.LoginScreen
import info.melikarashidifard.shopapplication.screen.SignupScreen

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    GlobalNavigation.navController = navController

    val isLoggedIn = Firebase.auth.currentUser!= null
    val firstPage = if(isLoggedIn) "home" else "auth"
    NavHost(navController = navController,startDestination = firstPage) {
        composable("auth"){
            AuthScreen(modifier,navController)
        }
        composable("login"){
            LoginScreen(modifier, navController)
        }

        composable("signup"){
            SignupScreen(modifier, navController)
        }
        composable("home"){
            HomeScreen(modifier, navController)
        }
        composable("categore-products/{categoryId}"){
            var categoryId = it.arguments?.getString("categoryId")
            CategoryProductaPage(modifier, categoryId?: "")
        }
        composable("product-details/{productId}"){
            var productId = it.arguments?.getString("productId")
            ProductDetailsPage(modifier, productId?: "")
        }
        composable("checkout") {
            CheckoutPage()
        }

    }

}
object GlobalNavigation{
    lateinit var navController: NavHostController
}