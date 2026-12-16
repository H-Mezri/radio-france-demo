package com.mezri.radiofrance.core.network

import com.apollographql.apollo.api.ApolloRequest
import com.apollographql.apollo.api.ApolloResponse
import com.apollographql.apollo.api.Operation
import com.apollographql.apollo.interceptor.ApolloInterceptor
import com.apollographql.apollo.interceptor.ApolloInterceptorChain
import com.apollographql.apollo.network.http.HttpInfo
import com.mezri.radiofrance.core.logging.Logger
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.onEach

internal class NetworkLoggingInterceptor(private val logger: Logger) : ApolloInterceptor {

    override fun <D : Operation.Data> intercept(
        request: ApolloRequest<D>,
        chain: ApolloInterceptorChain,
    ): Flow<ApolloResponse<D>> {
        val operationName = request.operation.name()
        logger.debug(NETWORK_LOG_TAG, "→ $operationName")

        return chain.proceed(request).onEach { response ->
            val exception = response.exception
            val errors = response.errors
            when {
                exception != null ->
                    logger.error(NETWORK_LOG_TAG, "← $operationName a échoué", exception)
                errors != null ->
                    logger.error(NETWORK_LOG_TAG, "← $operationName : erreurs GraphQL $errors")
                else -> {
                    val httpInfo = response.executionContext[HttpInfo]
                    val details = httpInfo?.let { "HTTP ${it.statusCode} (${it.endMillis - it.startMillis} ms)" }.orEmpty()
                    logger.debug(NETWORK_LOG_TAG, "← $operationName OK $details")
                }
            }
        }
    }
}