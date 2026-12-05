
package com.amqhi.shared.core

class NetworkCallback(private val nativeContextPtr: Long) {
    private external fun onResponse(ptr: Long, statusCode: Int, response: String, headers: Map<String, String>)
    private external fun onFailure(ptr: Long, errorCode: Short, data: String)

    fun onResponse(statusCode: Int, response: String, headers: Map<String, String>) {
        onResponse(nativeContextPtr, statusCode, response, headers)
    }

    fun onFailure(errorCode: Short, data: String) {
        onFailure(nativeContextPtr, errorCode, data)
    }
}
