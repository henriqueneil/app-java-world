package com.henriqueneil.world.service;

import com.henriqueneil.world.entity.CountryEntity;
import com.henriqueneil.world.exceptions.NotFoundException;
import com.henriqueneil.world.exceptions.ValidationException;
import com.henriqueneil.world.mapping.CountryMapper;
import com.henriqueneil.world.model.Country;
import com.henriqueneil.world.model.Language;
import com.henriqueneil.world.model.State;
import com.henriqueneil.world.repository.CountryRepository;
import com.henriqueneil.world.utils.WorldFileUtils;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.MockitoAnnotations;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@Slf4j
class CountryServiceTest {

    @Mock
    private CountryMapper mapper;

    @Mock
    private CountryRepository repository;

    @InjectMocks
    private CountryService service;

    @BeforeEach
    void setUp() throws Exception {
        try (var ignored = MockitoAnnotations.openMocks(this)) {
            log.info("Setting up mocks for CountryServiceTest");
        }
    }

    @Test
    void addCountry_ShouldReturnCountry_WhenCountryIsValid() {
        var country = new Country();
        var entity = new CountryEntity();

        when(this.mapper.toEntity(any(Country.class))).thenReturn(entity);
        when(this.repository.save(any(CountryEntity.class))).thenReturn(entity);
        when(this.mapper.fromEntity(any(CountryEntity.class))).thenReturn(country);

        var result = this.service.addCountry(country);

        assertNotNull(result);
        verify(this.repository).save(entity);
        verify(this.mapper, times(1)).toEntity(country);
        verify(this.mapper, times(1)).fromEntity(entity);
    }

    @Test
    void addCountry_ShouldThrowValidationException_WhenCountryIsNull() {
        assertThrows(ValidationException.class, () -> this.service.addCountry(null));
    }

    @Test
    void findAllCountries_ShouldReturnCountries_WhenParametersAreValid() {
        var entities = List.of(new CountryEntity(), new CountryEntity());

        when(this.mapper.fromParameters(anyMap())).thenReturn(new CountryEntity());
        when(this.mapper.fromEntity(any(CountryEntity.class))).thenReturn(new Country());
        when(this.repository.findAll(any(Specification.class))).thenReturn(entities);

        var result = this.service.findAllCountries(Map.of());

        assertNotNull(result);
        assertFalse(result.isEmpty());

        verify(this.mapper, times(1)).fromParameters(anyMap());
        verify(this.mapper, times(2)).fromEntity(any(CountryEntity.class));
        verify(this.repository, times(1)).findAll(any(Specification.class));
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"US", "CA"})
    void getCountry_ShouldReturnCountry_WhenCodeIsValid(String code) {
        var country = new Country();
        var entity = new CountryEntity();

        when(this.repository.findById(anyString())).thenReturn(Optional.of(entity));
        when(this.mapper.fromEntity(any(CountryEntity.class))).thenReturn(country);

        if (code != null && !code.isEmpty()) {
            Country result = this.service.getCountry(code);
            assertNotNull(result);
            verify(this.repository, times(1)).findById(code);
            verify(this.mapper, times(1)).fromEntity(entity);
        } else {
            assertThrows(ValidationException.class, () -> this.service.getCountry(code));
        }
    }

    @Test
    void getCountry_ShouldThrowNotFoundException_WhenCountryNotFound() {
        when(this.repository.findById(anyString())).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> this.service.getCountry("US"));
    }

    @Test
    void addCountriesAsync_ShouldReturnCountries_WhenCountriesAreValid() {
        var countries = List.of(new Country(), new Country());

        when(this.mapper.toEntity(any(Country.class))).thenReturn(new CountryEntity());
        when(this.repository.save(any(CountryEntity.class))).thenReturn(new CountryEntity());
        when(this.mapper.fromEntity(any(CountryEntity.class))).thenReturn(new Country());

        var result = this.service.addCountriesAsync(countries);

        assertNotNull(result);
        assertFalse(result.isEmpty());
        verify(this.repository, times(2)).save(any(CountryEntity.class));
        verify(this.mapper, times(2)).fromEntity(any(CountryEntity.class));
    }

    @Test
    void loadCountries_ShouldReturnCountries_WhenDataIsValid() {
        var country = new Country();
        var entity = new CountryEntity();
        var countries = new Country[2];
        var states = new State[]{};
        var languages = new Language[]{};

        countries[0] = Country.builder().code("BR").build();
        countries[1] = Country.builder().code("UK").build();

        try (MockedStatic<WorldFileUtils> utilities = mockStatic(WorldFileUtils.class)) {
            utilities.when(() -> WorldFileUtils.fromJson("countries.json", Country[].class)).thenReturn(countries);
            utilities.when(() -> WorldFileUtils.fromJson("states.json", State[].class)).thenReturn(states);
            utilities.when(() -> WorldFileUtils.fromJson("country-languages.json", Language[].class)).thenReturn(languages);

            when(this.mapper.toEntity(any(Country.class))).thenReturn(entity);
            when(this.repository.save(any(CountryEntity.class))).thenReturn(entity);
            when(this.mapper.fromEntity(any(CountryEntity.class))).thenReturn(country);

            var result = this.service.loadCountries();

            assertNotNull(result);
            assertFalse(result.isEmpty());

            verify(this.mapper, times(2)).toEntity(any(Country.class));
            verify(this.repository, times(2)).save(any(CountryEntity.class));
            verify(this.mapper, times(2)).fromEntity(any(CountryEntity.class));
        }
    }
}