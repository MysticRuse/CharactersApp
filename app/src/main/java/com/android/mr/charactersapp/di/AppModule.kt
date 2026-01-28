package com.android.mr.charactersapp.di

import com.android.mr.charactersapp.data.remote.CharacterApi
import com.android.mr.charactersapp.data.repository.CharacterRepositoryImpl
import com.android.mr.charactersapp.domain.repository.CharacterRepository
import com.android.mr.charactersapp.domain.usecases.GetCharactersUseCase
import com.android.mr.charactersapp.utils.Constants
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    // Network Module

    @Provides
    @Singleton
    fun provideLoggingInterceptor(): HttpLoggingInterceptor {
        // This is very useful for debugging network calls.
        // It logs the request and response details to Logcat.
        return HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(loggingInterceptor: HttpLoggingInterceptor) : OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()
    }

//    // These providers are NOT @Singleton because they must be re-created if the endpoint changes.
//    @Provides
//    fun provideDynamicBaseUrl(preferenceManager: PreferenceManager): String {
//        val selectedPath = preferenceManager.getEndpointPath()
//        // Find the matching enum case, or default to GOOD_DATA.
//        val endpoint = Endpoint.entries.find { it.path == selectedPath } ?: Endpoint.GOOD_DATA
//        return BASE_URL + endpoint.path
//    }

    /**
     * This provider creates a Retrofit instance. It's not a Singleton because
     * its baseUrl can change each time it's requested. It receives the dynamic
     * URL from the provideDynamicBaseUrl() function above.
     */
    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(Constants.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideCharacterApi(retrofit: Retrofit) : CharacterApi {
        return retrofit.create(CharacterApi::class.java)
    }

    // UseCase module
    @Provides
    @Singleton
    fun provideGetCharactersUsecase(repository: CharacterRepository) : GetCharactersUseCase {
        return GetCharactersUseCase(repository)
    }
}