package com.example.axisfridaycookie.di

import android.content.Context
import com.example.axisfridaycookie.model.RetrofitInstance
import com.example.axisfridaycookie.repository.KakaRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideKakaRepository(@ApplicationContext context: Context): KakaRepository {
        return KakaRepository(api = RetrofitInstance.api, context = context)
    }
}
