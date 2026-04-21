package com.marginguard.data.btcc

import com.google.gson.annotations.SerializedName

data class BtccTickerResponse(
    @SerializedName("symbol") val symbol: String? = null,
    @SerializedName("lastPrice") val lastPrice: String? = null,
    @SerializedName("volume") val volume: String? = null
)

data class BtccBalanceResponse(
    @SerializedName("code") val code: Int? = null,
    @SerializedName("msg") val msg: String? = null,
    @SerializedName("data") val data: BtccBalanceData? = null
)

data class BtccBalanceData(
    @SerializedName("assets") val assets: List<BtccAssetBalance>? = null,
    @SerializedName("balances") val balances: List<BtccAssetBalance>? = null
)

data class BtccAssetBalance(
    @SerializedName("asset") val asset: String? = null,
    @SerializedName("balance") val balance: String? = null,
    @SerializedName("available") val available: String? = null,
    @SerializedName("frozen") val frozen: String? = null
)

data class BtccCreateOrderRequest(
    @SerializedName("symbol") val symbol: String,
    @SerializedName("side") val side: String,
    @SerializedName("type") val type: String,
    @SerializedName("quantity") val quantity: String,
    @SerializedName("price") val price: String? = null
)

data class BtccCancelOrderRequest(
    @SerializedName("orderId") val orderId: String
)

data class BtccOrderResponse(
    @SerializedName("code") val code: Int? = null,
    @SerializedName("msg") val msg: String? = null,
    @SerializedName("data") val data: BtccOrderData? = null
)

data class BtccOrderData(
    @SerializedName("orderId") val orderId: String? = null,
    @SerializedName("symbol") val symbol: String? = null,
    @SerializedName("status") val status: String? = null
)