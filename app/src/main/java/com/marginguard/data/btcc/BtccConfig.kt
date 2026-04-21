package com.marginguard.data.btcc

object BtccConfig {
    const val MAINNET_BASE_URL = "https://api.btcc.com/"
    const val TESTNET_BASE_URL = "https://testapi.btcc.com/"

    const val TICKER_ENDPOINT = "v1/market/ticker"
    const val ACCOUNT_BALANCE_ENDPOINT = "v1/account/balance"
    const val ORDER_CREATE_ENDPOINT = "v1/order/create"
    const val ORDER_CANCEL_ENDPOINT = "v1/order/cancel"
    const val ORDER_DETAIL_ENDPOINT = "v1/order/orderDetail"

    const val HEADER_API_KEY = "X-BTCC-APIKEY"
    const val HEADER_SIGNATURE = "X-BTCC-SIGNATURE"
    const val HEADER_TIMESTAMP = "X-BTCC-TIMESTAMP"
    const val CONTENT_TYPE_JSON = "application/json"
}