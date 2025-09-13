package info.melikarashidifard.shopapplication.repository

import android.util.Log
import info.melikarashidifard.shopapplication.data.local.db.dao.CartDao
import info.melikarashidifard.shopapplication.data.local.db.entities.CartEntity

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CartRepository @Inject constructor (private val cartDao: CartDao) {

    suspend fun addToCart(cartItem: CartEntity): Boolean {
        return try {
            val result = cartDao.insertCartItem(cartItem)
            true
        } catch (e: Exception) {
            Log.i("ROOM_ERROR", e.message.toString())
            false

        }
    }


    suspend fun getCartItems(): Flow<List<CartEntity>> = cartDao.getCartItems()

    suspend fun updateItem(cartItem: CartEntity) {
        cartDao.updateCartItem(cartItem)
    }

    suspend fun removeItem(cartItem: CartEntity) {
        cartDao.deleteCartItem(cartItem)
    }

    suspend fun clearCart() {
        cartDao.deleteAllCartItems()
    }
}



