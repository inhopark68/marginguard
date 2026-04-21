package com.marginguard.data.btcc

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface BtccApi {

    @GET(BtccConfig.TICKER_ENDPOINT)
    suspend fun getTicker(
        @Query("symbol") symbol: String
    ): BtccTickerResponse

    @GET(BtccConfig.ACCOUNT_BALANCE_ENDPOINT)
    suspend fun getAccountBalance(): BtccBalanceResponse

    @POST(BtccConfig.ORDER_CREATE_ENDPOINT)
    suspend fun createOrder(
        @Body request: BtccCreateOrderRequest
    ): BtccOrderResponse

    @POST(BtccConfig.ORDER_CANCEL_ENDPOINT)
    suspend fun cancelOrder(
        @Body request: BtccCancelOrderRequest
    ): BtccOrderResponse

    @GET(BtccConfig.ORDER_DETAIL_ENDPOINT)
    suspend fun getOrderDetail(
        @Query("orderId") orderId: String
    ): BtccOrderResponse
}