package com.prashant.seekho_android_test.data.remote

sealed class ApiResult<out T> {
    data class Success<T>(val data: T) : ApiResult<T>()
    data class HttpError(
        val code: Int,
        val message: String?,
        val retryAfterSeconds: Long? = null
    ) : ApiResult<Nothing>()

    data class NetworkError(val throwable: Throwable) : ApiResult<Nothing>()
    data class UnknownError(val throwable: Throwable) : ApiResult<Nothing>()
}
