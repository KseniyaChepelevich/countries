package io.student.countries.service;

import io.student.countries.data.CountryEntity;
import io.student.countries.data.CountryRepository;
import io.student.countries.domain.CountryResponse;
import io.student.countries.domain.CountryUpdateDto;
import io.student.countries.domain.CreateCountryRequest;
import io.student.countries.domain.graphql.CountryGql;
import io.student.countries.domain.graphql.CountryInputGql;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DbCountryService implements CountryService {
    private final CountryRepository countryRepository;

    public DbCountryService(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }


    @Override
    public List<CountryResponse> allCountries() {
        return allGqlCountries().stream()
                .map(gqlCountry ->
                        new CountryResponse(
                                gqlCountry.id(),
                                gqlCountry.name(),
                                gqlCountry.countryCode()
                        )).toList();
    }

    @Override
    public List<CountryGql> allGqlCountries() {
        return countryRepository.findAll().stream()
                .map(ce -> new CountryGql(
                        ce.getId(),
                        ce.getName(),
                        ce.getCountryCode()
                )).toList();
    }

    @Override
    public Page<CountryGql> allGqlCountries(Pageable pageable) {
        return countryRepository.findAll(pageable)
                .map(ce -> new CountryGql(
                        ce.getId(),
                        ce.getName(),
                        ce.getCountryCode()
                ));
    }

    private CountryResponse mapToDomain(CountryEntity entity) {
        return new CountryResponse(entity.getId(), entity.getName(), entity.getCountryCode());
    }

    @Override
    public CountryResponse addCountry(CreateCountryRequest country) {
        CountryEntity entity = new CountryEntity();
        entity.setName(country.name());
        entity.setCountryCode(country.countryCode());
        CountryEntity saved = countryRepository.save(entity);
        return mapToDomain(saved);
    }

    @Override
    public CountryGql addCountryGql(CountryInputGql country) {
        CountryEntity ce = new CountryEntity();
        ce.setCountryCode(country.countryCode());
        ce.setName(country.name());
        CountryEntity saved = countryRepository.save(ce);
        return new CountryGql(
                saved.getId(),
                saved.getName(),
                saved.getCountryCode()
        );
    }

    @Override
    public CountryResponse findByCountryCode(String countryCode) {
        return CountryResponse.fromGqlCountry(countryGqlByCode(countryCode));


    }

    @Override
    public CountryGql countryGqlByCode(String countryCode) {
        return countryRepository.findByCountryCode(countryCode)
                .map(ce -> new CountryGql(
                        ce.getId(),
                        ce.getName(),
                        ce.getCountryCode()
                )).orElseThrow(() -> new RuntimeException("Страна с кодом " + countryCode + " не найдена"));
    }

    @Override
    public CountryResponse updateCountryName(String countryCode, CountryUpdateDto updateDto) {
        CountryEntity country = new CountryEntity();

        CountryResponse cr = findByCountryCode(countryCode);
        country.setName(updateDto.name());
        CountryEntity saved = countryRepository.save(country);
        return mapToDomain(saved);
    }
}
