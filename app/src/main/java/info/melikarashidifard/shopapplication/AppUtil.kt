package info.melikarashidifard.shopapplication

import android.content.Context
import android.content.SharedPreferences
import android.widget.Toast
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.firestore
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import info.melikarashidifard.shopapplication.model.ProductModel
import info.melikarashidifard.shopapplication.pages.getFakeProductsForCategory


object AppUtil {
    fun showToast(context: Context, message: String) {
        Toast.makeText(context, message, Toast.LENGTH_LONG).show()
    }
    private const val PREFS_NAME = "shop_prefs"
    private const val CART_KEY = "cart_items"
    fun addToCart(context: Context, product: ProductModel) {
        val prefs: SharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val gson = Gson()

        // گرفتن محصولات قبلی
        val json = prefs.getString(CART_KEY, null)
        val type = object : TypeToken<MutableList<ProductModel>>() {}.type
        val cartItems: MutableList<ProductModel> = if (json != null) gson.fromJson(json, type) else mutableListOf()

        // اضافه کردن محصول جدید
        cartItems.add(product)

        // ذخیره مجدد
        prefs.edit().putString(CART_KEY, gson.toJson(cartItems)).apply()
    }

    fun getCartItems(context: Context): List<ProductModel> {
        val prefs: SharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val gson = Gson()
        val json = prefs.getString(CART_KEY, null)
        val type = object : TypeToken<List<ProductModel>>() {}.type
        return if (json != null) gson.fromJson(json, type) else emptyList()
    }

    val favoriteProducts = mutableListOf<ProductModel>()

    fun addToFavorite(product: ProductModel) {
        if (!favoriteProducts.any { it.id == product.id }) {
            favoriteProducts.add(product)
        }
    }

    fun removeFromFavorite(product: ProductModel) {
        favoriteProducts.removeAll { it.id == product.id }
    }

    fun isFavorite(product: ProductModel): Boolean {
        return favoriteProducts.any { it.id == product.id }
    }
    fun getAllFakeProducts(): List<ProductModel> {
        return listOf(
            getFakeProductsForCategory("لباس"),
            getFakeProductsForCategory("آشپزخانه"),
            getFakeProductsForCategory("الکترونیکی"),
            getFakeProductsForCategory("میوه و سبزیجات"),
            getFakeProductsForCategory("ورزشی")
        ).flatten()
    }



}