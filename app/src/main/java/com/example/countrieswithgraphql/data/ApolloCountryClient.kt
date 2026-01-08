package com.example.countrieswithgraphql.data

import com.apollographql.apollo.ApolloClient
import com.example.CountriesQuery
import com.example.CountryQuery
import com.example.countrieswithgraphql.data.toSimpleCountry
import com.example.countrieswithgraphql.domain.CountryClient
import com.example.countrieswithgraphql.domain.DetailedCountry
import com.example.countrieswithgraphql.domain.SimpleCountry

class ApolloCountryClient(
    private val apolloClient: ApolloClient,
) : CountryClient {
    override suspend fun getCountries(): List<SimpleCountry> {
        return apolloClient
            .query(CountriesQuery())
            .execute()
            .data
            ?.countries
            ?.map { it.toSimpleCountry() }
            ?: emptyList()
    }

    override suspend fun getCountry(code: String): DetailedCountry? {
        return apolloClient
            .query(CountryQuery(code))
            .execute()
            .data
            ?.country
            ?.toDetailedCountry()
    }
}