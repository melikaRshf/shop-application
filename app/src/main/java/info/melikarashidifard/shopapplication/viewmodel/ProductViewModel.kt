package info.melikarashidifard.shopapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import info.melikarashidifard.shopapplication.data.local.db.entities.CartEntity

import info.melikarashidifard.shopapplication.repository.CartRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlinx.coroutines.flow.collectLatest





@HiltViewModel
class ProductViewModel @Inject constructor(
    private val repository: CartRepository
) : ViewModel(){

    private val _message = MutableSharedFlow<String>()
    val message: SharedFlow<String> = _message


    fun addProduct(product: CartEntity) {
        viewModelScope.launch {
            val result = repository.addToCart(product)
            _message.emit(if (result) "ذخیره شد" else "ناموفق")
        }
    }

    private val _cartItems = MutableStateFlow<List<CartEntity>>(emptyList())
    val cartItems: StateFlow<List<CartEntity>> = _cartItems

    init {
        getCartItems()
    }

    fun getCartItems() {
        viewModelScope.launch {
            repository.getCartItems().collect { list ->
                _cartItems.value = list
            }
        }
    }

    fun updateProduct(product: CartEntity) {
        viewModelScope.launch {
            repository.updateItem(product)
            getCartItems()
        }
    }

    // حذف محصول
    fun removeProduct(product: CartEntity) {
        viewModelScope.launch {
            repository.removeItem(product)
            getCartItems()
        }
    }

    // پاک کردن کل سبد خرید
    fun clearCart() {
        viewModelScope.launch {
            repository.clearCart()
            getCartItems()
        }
    }


}

