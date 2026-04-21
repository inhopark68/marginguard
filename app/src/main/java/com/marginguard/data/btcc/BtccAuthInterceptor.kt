package com.marginguard.data.btcc

import okhttp3.Interceptor
import okhttp3.Response
import okio.Buffer

class BtccAuthInterceptor(
    private val apiKey: String,
    private val secretKey: String
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()

        val timestamp = System.currentTimeMillis().toString()
        val endpoint = request.url.encodedPath
        val queryString = request.url.encodedQuery ?: ""

        val bodyString = request.body?.let { body ->
            val buffer = Buffer()
            body.writeTo(buffer)
            buffer.readUtf8()
        } ?: ""

        val payload = BtccSigner.buildPayload(
            timestamp = timestamp,
            method = request.method,
            endpoint = endpoint,
            queryString = queryString,
            body = bodyString
        )

        val signature = BtccSigner.hmacSha256Hex(secretKey, payload)

        val newRequest = request.newBuilder()
            .addHeader(BtccConfig.HEADER_API_KEY, apiKey)
            .addHeader(BtccConfig.HEADER_TIMESTAMP, timestamp)
            .addHeader(BtccConfig.HEADER_SIGNATURE, signature)
            .addHeader("Content-Type", BtccConfig.CONTENT_TYPE_JSON)
            .build()

        return chain.proceed(newRequest)
    }
}