package com.mezri.radiofrance.feature.home.data

import com.apollographql.apollo.ApolloClient
import com.mezri.radiofrance.core.domain.DomainResult
import com.mezri.radiofrance.core.network.executeAsResult
import com.mezri.radiofrance.feature.home.graphql.GetStationsQuery

internal class StationsRemoteDataSource(private val apolloClient: ApolloClient) {
    suspend fun getStations(): DomainResult<GetStationsQuery.Data> =
        apolloClient.executeAsResult(GetStationsQuery())
}