package com.marginguard.data.remote.websocket

import com.marginguard.domain.model.PriceTick
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.WebSocket
import okhttp3.WebSocketListener
import okio.ByteString
import org.json.JSONObject
import javax.inject.Inject
import javax.inject.Singleton
import javax.inject.Named


@Singleton
class PriceWebSocketClient @Inject constructor(
    @Named("publicBtccClient") private val okHttpClient: OkHttpClient,
    private val priceTickMemoryStore: PriceTickMemoryStore
) {
    private var webSocket: WebSocket? = null

    fun connect(
        symbols: List<String>,
        onPriceUpdate: (PriceTick) -> Unit
    ) {
        val normalizedSymbols = symbols
            .map { it.trim().lowercase() }
            .filter { it.isNotBlank() }
            .distinct()

        if (normalizedSymbols.isEmpty()) return

        // Binance USDⓈ-M Futures Mark Price Stream
        val streamNames = normalizedSymbols.joinToString("/") { "$it@markPrice@1s" }
        val url = "wss://fstream.binance.com/stream?streams=$streamNames"

        webSocket?.close(1000, "Replacing connection")

        val request = Request.Builder()
            .url(url)
            .build()

        webSocket = okHttpClient.newWebSocket(
            request,
            object : WebSocketListener() {
                override fun onOpen(webSocket: WebSocket, response: Response) = Unit

                override fun onMessage(webSocket: WebSocket, text: String) {
                    handleMessage(text, onPriceUpdate)
                }

                override fun onMessage(webSocket: WebSocket, bytes: ByteString) = Unit

                override fun onClosing(webSocket: WebSocket, code: Int, reason: String) {
                    webSocket.close(1000, null)
                }

                override fun onFailure(webSocket: WebSocket, t: Throwable, response: Response?) {
                    t.printStackTrace()
                }
            }
        )
    }

    fun disconnect() {
        webSocket?.close(1000, "Closed by user")
        webSocket = null
    }

    private fun handleMessage(
        text: String,
        onPriceUpdate: (PriceTick) -> Unit
    ) {
        try {
            val root = JSONObject(text)
            val data = root.optJSONObject("data") ?: return

            val symbol = data.optString("s").trim().uppercase()
            if (symbol.isBlank()) return

            val priceString = data.optString("p")
            val currentPrice = priceString.toDoubleOrNull() ?: return

            val eventTime = data.optLong("E", System.currentTimeMillis())

            val tick = PriceTick(
                symbol = symbol,
                price = currentPrice,
                timestamp = eventTime
            )

            priceTickMemoryStore.updatePrice(symbol, currentPrice)
            onPriceUpdate(tick)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}