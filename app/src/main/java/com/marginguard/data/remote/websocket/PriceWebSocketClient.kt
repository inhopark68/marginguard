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

@Singleton
class PriceWebSocketClient @Inject constructor(
    private val okHttpClient: OkHttpClient,
    private val priceTickMemoryStore: PriceTickMemoryStore
) {
    private var webSocket: WebSocket? = null

    fun connect(symbols: List<String>, onPriceUpdate: (PriceTick) -> Unit) {
        val streamNames = symbols.joinToString("/") { "${it.lowercase()}@markPrice" }
        val url = "wss://fstream.binance.com/stream?streams=$streamNames"

        webSocket?.close(1000, "Replacing connection")

        val request = Request.Builder().url(url).build()
        webSocket = okHttpClient.newWebSocket(request, object : WebSocketListener() {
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
        })
    }

    fun disconnect() {
        webSocket?.close(1000, "Closed by user")
        webSocket = null
    }

    private fun handleMessage(text: String, onPriceUpdate: (PriceTick) -> Unit) {
        try {
            val json = JSONObject(text)
            val data = json.getJSONObject("data")
            val symbol = data.getString("s")
            val currentPrice = data.getString("p").toDouble()
            val previousPrice = priceTickMemoryStore.getPreviousPrice(symbol)
            val tick = PriceTick(symbol, previousPrice, currentPrice, System.currentTimeMillis())
            onPriceUpdate(tick)
            priceTickMemoryStore.updatePrice(symbol, currentPrice)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
