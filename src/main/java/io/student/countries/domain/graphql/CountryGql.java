package io.student.countries.domain.graphql;

import java.util.UUID;

public record CountryGql(UUID id, String name, String countryCode) {
}
