package com.henriqueneil.world.specification;

import com.henriqueneil.world.entity.CountryEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class CountrySpecificationTest {

    private CountryEntity countryEntity;
    private Map<String, String> parameters;

    @BeforeEach
    void setUp() {
        countryEntity = new CountryEntity();
        parameters = new HashMap<>();
    }

    @Test
    void shouldReturnSpecification_WhenNoParametersProvided() {
        var specification = CountrySpecification.of(countryEntity).parameters(parameters);
        var spec = specification.toSpecification();
        assertNotNull(spec);
    }

    @Test
    void shouldReturnSpecification_WhenStartDateProvided() {
        parameters.put("startDate", "2020-01-01");
        var specification = CountrySpecification.of(countryEntity).parameters(parameters);
        var spec = specification.toSpecification();
        assertNotNull(spec);
    }

    @Test
    void shouldReturnSpecification_WhenEndDateProvided() {
        parameters.put("endDate", "2020-12-31");
        var specification = CountrySpecification.of(countryEntity).parameters(parameters);
        var spec = specification.toSpecification();
        assertNotNull(spec);
    }

    @Test
    void shouldReturnSpecification_WhenPopulationLessThanProvided() {
        parameters.put("populationLessThan", "1000000");
        var specification = CountrySpecification.of(countryEntity).parameters(parameters);
        var spec = specification.toSpecification();
        assertNotNull(spec);
    }

    @Test
    void shouldReturnSpecification_WhenPopulationGreaterThanProvided() {
        parameters.put("populationGreaterThan", "500000");
        var specification = CountrySpecification.of(countryEntity).parameters(parameters);
        var spec = specification.toSpecification();
        assertNotNull(spec);
    }

    @Test
    void shouldReturnSpecification_WhenAllParametersProvided() {
        parameters.put("startDate", "2020-01-01");
        parameters.put("endDate", "2020-12-31");
        parameters.put("populationLessThan", "1000000");
        parameters.put("populationGreaterThan", "500000");
        var specification = CountrySpecification.of(countryEntity).parameters(parameters);
        var spec = specification.toSpecification();
        assertNotNull(spec);
    }
}