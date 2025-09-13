package info.melikarashidifard.shopapplication.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import info.melikarashidifard.shopapplication.data.local.db.MyDataBase
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideMyDataBase(@ApplicationContext context: Context): MyDataBase {
        return Room.databaseBuilder(
            context,
            MyDataBase::class.java,
            MyDataBase.DB_NAME

        ).build()

    }
    @Provides
    fun provideCartDao(db: MyDataBase): info.melikarashidifard.shopapplication.data.local.db.dao.CartDao {
        return db.cartDao()
    }
}

