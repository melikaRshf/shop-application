package info.melikarashidifard.shopapplication.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import info.melikarashidifard.shopapplication.data.local.db.dao.CartDao
import info.melikarashidifard.shopapplication.data.local.db.entities.CartEntity


@Database(
    entities = [
        CartEntity::class
    ],
    version = MyDataBase.VERSION,
    exportSchema = false

)

abstract class MyDataBase: RoomDatabase() {

    companion object{
        const val VERSION = 2
        const val DB_NAME = "Shope_dd"

    }

    abstract fun cartDao(): CartDao



}




