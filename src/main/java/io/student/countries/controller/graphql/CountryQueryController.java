 package io.student.countries.controller.graphql;


import io.student.countries.domain.graphql.CountryGql;
import io.student.countries.service.CountryService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Slice;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;



@Controller
public class CountryQueryController {

    private final CountryService countryService;

    public CountryQueryController(CountryService countryService) {
        this.countryService = countryService;
    }

    @QueryMapping
    public Slice<CountryGql> countries(@Argument int page, @Argument int size) {
        return countryService.allGqlCountries(PageRequest.of(
                page, size));
    }

    @QueryMapping
    public CountryGql country(@Argument String countryCode) {
        return countryService.countryGqlByCode(countryCode);
    }
}
