package com.jenugumpu.di

import android.content.Context
import androidx.room.Room
import com.jenugumpu.data.local.JenuGumpuDatabase
import com.jenugumpu.data.local.dao.BatchDao
import com.jenugumpu.data.local.dao.HarvestDao
import com.jenugumpu.utils.FirebaseAuthHelper
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): JenuGumpuDatabase {
        return Room.databaseBuilder(
            context,
            JenuGumpuDatabase::class.java,
            "jenu_gumpu_database"
        ).build()
    }

    @Provides
    fun provideHarvestDao(db: JenuGumpuDatabase): HarvestDao = db.harvestDao()

    @Provides
    fun provideBatchDao(db: JenuGumpuDatabase): BatchDao = db.batchDao()

    @Provides
    @Singleton
    fun provideAuthHelper(@ApplicationContext context: Context): FirebaseAuthHelper {
        return FirebaseAuthHelper(context)
    }
}
