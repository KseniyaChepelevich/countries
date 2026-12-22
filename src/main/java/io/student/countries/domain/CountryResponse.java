package io.student.countries.domain;

import io.student.countries.domain.graphql.CountryGql;

import java.util.UUID;

public record CountryResponse(UUID id, String name, String countryCode) {


     public static CountryResponse fromGqlCountry(CountryGql countryGql) {
         return new CountryResponse(
                 countryGql.id(),
                 countryGql.name(),
                 countryGql.countryCode()
         );
     }
}


