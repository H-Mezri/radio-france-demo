package com.mezri.radiofrance.core.network

import com.apollographql.apollo.ApolloClient
import com.apollographql.apollo.interceptor.ApolloInterceptor
import com.apollographql.cache.normalized.sql.SqlNormalizedCacheFactory
import com.apollographql.cache.normalized.storeReceivedDate
import com.mezri.radiofrance.core.logging.Logger
import com.mezri.radiofrance.core.network.graphql.cache.Cache.cache

private const val RF_GRAPHQL_URL = "https://openapi.radiofrance.fr/v1/graphql"
private const val CACHE_DB_NAME = "radiofrance.db"
internal const val NETWORK_LOG_TAG = "Network"

internal fun createApolloClient(logger: Logger): ApolloClient {
    val builder = ApolloClient.Builder()
        .serverUrl(RF_GRAPHQL_URL)
        .cache(SqlNormalizedCacheFactory(CACHE_DB_NAME))
        .storeReceivedDate(true)
        .addInterceptor(
            NetworkLoggingInterceptor(logger),
            ApolloInterceptor.InsertionPoint.BeforeNetwork
        )
        .addHttpInterceptor(ApiKeyInterceptor(ApiConfig.RF_API_KEY))

    return builder.build()
}