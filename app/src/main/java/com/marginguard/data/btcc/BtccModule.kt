package com.marginguard.data.btcc

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object BtccModule {

    fun createPublicApi(
        useTestnet: Boolean = false
    ): BtccApi {
        val baseUrl = if (useTestnet) {
            BtccConfig.TESTNET_BASE_URL
        } else {
            BtccConfig.MAINNET_BASE_URL
        }

        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        val client = OkHttpClient.Builder()
            .addInterceptor(logging)
            .connectTimeout(20, TimeUnit.SECONDS)
            .readTimeout(20, TimeUnit.SECONDS)
            .writeTimeout(20, TimeUnit.SECONDS)
            .build()

        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(BtccApi::class.java)
    }

    fun createPrivateApi(
        apiKey: String,
        secretKey: String,
        useTestnet: Boolean = false
    ): BtccApi {
        val baseUrl = if (useTestnet) {
            BtccConfig.TESTNET_BASE_URL
        } else {
            BtccConfig.MAINNET_BASE_URL
        }

        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        val client = OkHttpClient.Builder()
            .addInterceptor(BtccAuthInterceptor(apiKey, secretKey))
            .addInterceptor(logging)
            .connectTimeout(20, TimeUnit.SECONDS)
            .readTimeout(20, TimeUnit.SECONDS)
            .writeTimeout(20, TimeUnit.SECONDS)
            .build()

        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(BtccApi::class.java)
    }
}