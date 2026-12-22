package io.student.countries.service;

import io.student.countries.domain.CountryResponse;
import io.student.countries.domain.CountryUpdateDto;
import io.student.countries.domain.CreateCountryRequest;
import io.student.countries.domain.graphql.CountryGql;
import io.student.countries.domain.graphql.CountryInputGql;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;

import java.util.List;

public interface CountryService {
    List<CountryResponse> allCountries();


    List<CountryGql> allGqlCountries();

    Slice<CountryGql> allGqlCountries(Pageable pageable);

    CountryResponse addCountry(CreateCountryRequest country);

    CountryGql addCountryGql(CountryInputGql country);

    CountryResponse findByCountryCode(String countryCode);

    CountryGql countryGqlByCode(String countryCode);

    CountryResponse updateCountryName(String countryCode, CountryUpdateDto updateDto);
}
