 package io.student.countries.controller.graphql;


 import io.student.countries.domain.graphql.CountryGql;
 import io.student.countries.domain.graphql.CountryInputGql;
 import io.student.countries.service.CountryService;
 import org.springframework.graphql.data.method.annotation.Argument;
 import org.springframework.graphql.data.method.annotation.MutationMapping;
 import org.springframework.stereotype.Controller;


 @Controller
 public class CountryMutationController {

     private final CountryService countryService;

     public CountryMutationController(CountryService countryService) {
         this.countryService = countryService;
     }

     @MutationMapping
     public CountryGql addCountry(@Argument CountryInputGql input) {
         return countryService.addCountryGql(input);
     }


 }
