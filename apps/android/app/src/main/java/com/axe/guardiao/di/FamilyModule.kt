package com.axe.guardiao.di
import android.content.Context
import com.axe.guardiao.security.KeystoreCipher
import com.axe.guardiao.storage.*
import dagger.*
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
@Module @InstallIn(SingletonComponent::class)
object FamilyModule {
 @Provides @Singleton fun family(@ApplicationContext context:Context,cipher:KeystoreCipher)=LocalFamilyRepository(FamilyContactStore(EncryptedRecordStore(context,cipher,"family")),ConsentStore(EncryptedRecordStore(context,cipher,"consent")))
}