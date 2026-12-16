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
    @Provides @Singleton fun eventPrivacy(db: com.axe.guardiao.storage.GuardiaoDatabase,cipher:KeystoreCipher) = com.axe.guardiao.storage.LocalEventPrivacy(db.eventDao(),com.axe.guardiao.storage.EventCodec(cipher))
    @Provides @Singleton fun databaseKey(@dagger.hilt.android.qualifiers.ApplicationContext context: android.content.Context, cipher: KeystoreCipher) = com.axe.guardiao.security.DatabaseKey(context,cipher)
    @Provides @Singleton fun databaseFactory(@dagger.hilt.android.qualifiers.ApplicationContext context: android.content.Context, keys: com.axe.guardiao.security.DatabaseKey) = com.axe.guardiao.storage.EncryptedDatabaseFactory(context,keys)
    @Provides @Singleton fun database(factory: com.axe.guardiao.storage.EncryptedDatabaseFactory) = factory.create()
    @Provides @Singleton fun outbox(db: com.axe.guardiao.storage.GuardiaoDatabase, cipher: KeystoreCipher): com.axe.guardiao.domain.EventOutbox = com.axe.guardiao.storage.RoomEventOutbox(db.eventDao(),com.axe.guardiao.storage.EventCodec(cipher))
    @Provides fun processor(outbox: com.axe.guardiao.domain.EventOutbox) = com.axe.guardiao.domain.EventProcessor(outbox)

    @Provides @Singleton fun cipher(): KeystoreCipher = KeystoreCipher()
    @Provides @Singleton fun http(): OkHttpClient = secureHttpClient()
}
