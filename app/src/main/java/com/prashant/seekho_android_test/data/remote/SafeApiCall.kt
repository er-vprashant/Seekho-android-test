package com.prashant.seekho_android_test.data.remote

import retrofit2.Response
import kotlinx.coroutines.CancellationException
import java.io.IOException

suspend inline fun <T> safeApiCall(
    crossinline block: suspend () -> Response<T>
): ApiResult<T> {
    return try {
        val response = block()
        val body = response.body()

        if (response.isSuccessful && body != null) {
            ApiResult.Success(body)
        } else {
            val retryAfterSeconds = response.headers()["Retry-After"]?.toLongOrNull()
            ApiResult.HttpError(
                code = response.code(),
                message = response.errorBody()?.string() ?: response.message(),
                retryAfterSeconds = retryAfterSeconds
            )
        }
    } catch (e: IOException) {
        ApiResult.NetworkError(e)
    } catch (e: CancellationException) {
        throw e
    } catch (t: Throwable) {
        ApiResult.UnknownError(t)
    }
}

class ApiException(message: String) : RuntimeException(message)
