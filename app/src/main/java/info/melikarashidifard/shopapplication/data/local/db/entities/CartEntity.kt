// CartItem.kt
package info.melikarashidifard.shopapplication.data.local.db.entities

import androidx.room.Entity
import androidx.room.PrimaryKey



@Entity(
    tableName = "cart_items"
)
data class CartEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String = "",
    val description: String = "",
    val price: String = "",
    val actualprice: String = "",
    val category: String = "",
    val images:Int = 0,
    val quantity: Int = 1
)
