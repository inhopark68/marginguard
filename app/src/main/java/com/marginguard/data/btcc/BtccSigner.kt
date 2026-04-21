package com.marginguard.data.btcc

import java.nio.charset.StandardCharsets
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

object BtccSigner {

    fun buildPayload(
        timestamp: String,
        method: String,
        endpoint: String,
        queryString: String = "",
        body: String = ""
    ): String {
        return timestamp + method.uppercase() + endpoint + queryString + body
    }

    fun hmacSha256Hex(secret: String, payload: String): String {
        val mac = Mac.getInstance("HmacSHA256")
        val secretKey = SecretKeySpec(
            secret.toByteArray(StandardCharsets.UTF_8),
            "HmacSHA256"
        )
        mac.init(secretKey)
        val hash = mac.doFinal(payload.toByteArray(StandardCharsets.UTF_8))
        return hash.joinToString("") { "%02x".format(it) }
    }
}