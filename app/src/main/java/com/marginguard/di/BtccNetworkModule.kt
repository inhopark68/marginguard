package com.marginguard.di

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.marginguard.BuildConfig
import com.marginguard.data.btcc.BtccApi
import com.marginguard.data.btcc.BtccAuthInterceptor
import com.marginguard.data.btcc.BtccConfig
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Named
import javax.inject.Singleton
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

@Module
@InstallIn(SingletonComponent::class)
object BtccNetworkModule {

    @Provides
    @Singleton
    fun provideGson(): Gson {
        return GsonBuilder().create()
    }

    @Provides
    @Singleton
    @Named("publicBtccClient")
    fun providePublicBtccClient(): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        return OkHttpClient.Builder()
            .addInterceptor(logging)
            .connectTimeout(20, TimeUnit.SECONDS)
            .readTimeout(20, TimeUnit.SECONDS)
            .writeTimeout(20, TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    @Named("privateBtccClient")
    fun providePrivateBtccClient(): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        return OkHttpClient.Builder()
            .addInterceptor(
                BtccAuthInterceptor(
                    apiKey = BuildConfig.BTCC_API_KEY,
                    secretKey = BuildConfig.BTCC_SECRET_KEY
                )
            )
            .addInterceptor(logging)
            .connectTimeout(20, TimeUnit.SECONDS)
            .readTimeout(20, TimeUnit.SECONDS)
            .writeTimeout(20, TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    @Named("publicBtccRetrofit")
    fun providePublicBtccRetrofit(
        @Named("publicBtccClient") client: OkHttpClient,
        gson: Gson
    ): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BtccConfig.MAINNET_BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
    }

    @Provides
    @Singleton
    @Named("privateBtccRetrofit")
    fun providePrivateBtccRetrofit(
        @Named("privateBtccClient") client: OkHttpClient,
        gson: Gson
    ): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BtccConfig.MAINNET_BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
    }

    @Provides
    @Singleton
    @Named("publicBtccApi")
    fun providePublicBtccApi(
        @Named("publicBtccRetrofit") retrofit: Retrofit
    ): BtccApi {
        return retrofit.create(BtccApi::class.java)
    }

    @Provides
    @Singleton
    @Named("privateBtccApi")
    fun providePrivateBtccApi(
        @Named("privateBtccRetrofit") retrofit: Retrofit
    ): BtccApi {
        return retrofit.create(BtccApi::class.java)
    }
}