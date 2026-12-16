package com.mezri.radiofrance.core.network

import com.apollographql.apollo.ApolloClient
import com.apollographql.apollo.api.Query
import com.mezri.radiofrance.core.domain.DomainError
import com.mezri.radiofrance.core.domain.DomainResult

suspend fun <D : Query.Data> ApolloClient.executeAsResult(query: Query<D>): DomainResult<D> {
    val data = query(query).execute().data
    return if (data != null) {
        DomainResult.Success(data)
    } else {
        DomainResult.Failure(DomainError.Unknown)
    }
}