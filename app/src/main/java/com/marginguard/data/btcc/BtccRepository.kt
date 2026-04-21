package com.marginguard.data.btcc

import javax.inject.Inject
import javax.inject.Named

class BtccRepository @Inject constructor(
    @Named("publicBtccApi") private val publicApi: BtccApi,
    @Named("privateBtccApi") private val privateApi: BtccApi
) {

    suspend fun getTickerPrice(symbol: String): String {
        val response = publicApi.getTicker(symbol)
        return response.lastPrice
            ?: throw IllegalStateException("lastPrice 필드가 없습니다.")
    }

    suspend fun getBalances(): List<BtccAssetBalance> {
        val response = privateApi.getAccountBalance()
        return response.data?.assets
            ?: response.data?.balances
            ?: emptyList()
    }

    suspend fun createLimitBuyOrder(
        symbol: String,
        quantity: String,
        price: String
    ): BtccOrderResponse {
        return privateApi.createOrder(
            BtccCreateOrderRequest(
                symbol = symbol,
                side = "BUY",
                type = "LIMIT",
                quantity = quantity,
                price = price
            )
        )
    }

    suspend fun cancelOrder(orderId: String): BtccOrderResponse {
        return privateApi.cancelOrder(
            BtccCancelOrderRequest(orderId = orderId)
        )
    }

    suspend fun getOrderDetail(orderId: String): BtccOrderResponse {
        return privateApi.getOrderDetail(orderId)
    }
}