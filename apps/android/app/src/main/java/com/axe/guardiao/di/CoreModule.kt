package com.axe.guardiao.di
import com.axe.guardiao.security.KeystoreCipher
import com.axe.guardiao.network.secureHttpClient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import okhttp3.OkHttpClient
@Module
@InstallIn(SingletonComponent::class)
object CoreModule {
    @Provides @Singleton fun cipher(): KeystoreCipher = KeystoreCipher()
    @Provides @Singleton fun http(): OkHttpClient = secureHttpClient()
}
