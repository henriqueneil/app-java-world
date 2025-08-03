package com.henriqueneil.world.service;

import com.henriqueneil.world.exceptions.NotFoundException;
import com.henriqueneil.world.exceptions.ValidationException;
import com.henriqueneil.world.mapping.CountryMapper;
import com.henriqueneil.world.model.Country;
import com.henriqueneil.world.model.Language;
import com.henriqueneil.world.model.State;
import com.henriqueneil.world.repository.CountryRepository;
import com.henriqueneil.world.specification.CountrySpecification;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import static com.henriqueneil.world.utils.WorldFileUtils.fromJson;
import static java.util.Optional.ofNullable;

@Service
@Transactional
@AllArgsConstructor
public class CountryService {

    private final CountryMapper mapper;
    private final CountryRepository repository;

    public Country addCountry(Country country) {
        return ofNullable(country)
                .map(this.mapper::toEntity)
                .map(this.repository::save)
                .map(this.mapper::fromEntity)
                .orElseThrow(() -> new ValidationException("Country cannot be null"));
    }

    public List<Country> findAllCountries(final Map<String, String> parameters) {
        var specification = CountrySpecification.of(this.mapper.fromParameters(parameters))
                .parameters(parameters).toSpecification();

        return this.repository.findAll(specification).stream()
                .map(this.mapper::fromEntity)
                .toList();
    }

    public Country getCountry(String code) {
        return ofNullable(code)
                .map(this.repository::findById)
                .orElseThrow(() -> new ValidationException("Country code cannot be null"))
                .map(this.mapper::fromEntity)
                .orElseThrow(() -> new NotFoundException("Country not found"));
    }

    public List<Country> addCountriesAsync(List<Country> countries) {
        var futures = countries.stream().map(this::addCountryAsync).toList();
        return CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]))
                .thenApplyAsync(ignore -> futures.stream()
                        .map(CompletableFuture::join).toList())
                .join();
    }

    public List<Country> loadCountries() {
        var countries = Arrays.stream(fromJson("countries.json", Country[].class)).toList();
        var states = Arrays.stream(fromJson("states.json", State[].class)).toList();
        var languages = Arrays.stream(fromJson("country-languages.json", Language[].class)).toList();

        for (var country : countries) {
            country.setStates(states.stream()
                    .filter(state -> state.getCode().equals(country.getCode()))
                    .toList());
            country.setLanguages(languages.stream()
                    .filter(language -> language.getCode().equals(country.getCode()))
                    .toList());
        }

        return this.addCountriesAsync(countries);
    }

    private CompletableFuture<Country> addCountryAsync(Country country) {
        return CompletableFuture.supplyAsync(() -> addCountry(country));
    }
}