package com.example.philliplacknertutorial.ui.features.retrofit_practice.core

import kotlinx.coroutines.CancellationException
import org.json.JSONObject
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import java.util.concurrent.TimeoutException

abstract class ECException(
    override val message: String,
    open val code: Int? = null
) : Exception(message) {

    companion object {
        fun resolveException(err: Throwable): ECException {
            // Never swallow coroutine cancellation.
            if (err is CancellationException) {
                throw err
            }

            return when (err) {
                is HttpException -> resolveHttpException(err)

                is SocketTimeoutException,
                is TimeoutException -> InternetConnectException(
                    kTimeOutError,
                    0
                )

                is SocketException,
                is UnknownHostException -> InternetConnectException(
                    kInternetConnectionError,
                    0
                )

                is IOException -> InternetConnectException(
                    kInternetConnectionError,
                    0
                )

                else -> OtherExceptions(
                    kDefaultError,
                    0
                )
            }
        }

        private fun resolveHttpException(
            err: HttpException
        ): ECException {
            val statusCode = err.code()
            val serverMessage = try {
                err.response()
                    ?.errorBody()
                    ?.string()
                    ?.let { body ->
                        JSONObject(body).optString("message")
                            .takeIf { it.isNotBlank() }
                    }
            } catch (_: Exception) {
                null
            }

            return when (statusCode) {
                500, 502 -> InternalServerException(
                    code = statusCode
                )

                401 -> UnAuthorizedException(
                    code = statusCode,
                )

                522 -> OtherExceptions(
                    kDefaultError,
                    statusCode
                )

                404 -> OtherExceptions(
                    kNotFoundError,
                    statusCode
                )

                413 -> OtherExceptions(
                    kFileTooLarge,
                    statusCode
                )

                400, 403, 409 -> OtherExceptions(
                    serverMessage ?: kDefaultError,
                    statusCode
                )

                else -> OtherExceptions(
                    serverMessage ?: kDefaultError,
                    statusCode
                )
            }
        }
    }
}

class OtherExceptions(
    msg: String?,
    override val code: Int? = null
) : ECException(msg ?: kDefaultError, code)

class InternetConnectException(
    message: String,
    override val code: Int? = null
) : ECException(message, code)

class InternalServerException(
    override val code: Int? = null,
    msg: String? = null
) : ECException(msg ?: kServerError, code)

class UnAuthorizedException(
    override val code: Int? = null
) : ECException(kInvalidCredential, code)

const val kInternetConnectionError =
    "Connection Error! Please confirm that you are connected to the internet."

const val kTimeOutError =
    "Connection timeout. Please check your internet connection."

const val kServerError =
    "Oops! A problem occurred in the server, Please contact admin"

const val kFormatError =
    "Unable to process data at this time."

const val kInvalidCredential =
    "Invalid request credential(s)!"

const val kDefaultError =
    "Oops something went wrong! Please try after some time"

const val kBadRequestError =
    "Invalid Credential(s)!"

const val kFileTooLarge = "File too large."

const val kUserNotFound = "User does not exist!"

const val kNotFoundError =
    "An error occurred, please try again."

const val kRequestCancelledError =
    "Request to server was cancelled."
