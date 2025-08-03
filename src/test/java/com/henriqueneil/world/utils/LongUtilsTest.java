package com.henriqueneil.world.utils;

import com.henriqueneil.world.exceptions.ValidationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongUtilsTest {

    @Test
    void shouldCompute_WhenValidNumberIsProvided() {
        LongUtils longUtils = LongUtils.of("12345");
        assertEquals(12345L, longUtils.compute());
    }

    @Test
    void shouldReturnNull_WhenInvalidNumberIsProvidedWithReturnNull() {
        LongUtils longUtils = LongUtils.of("invalid").returnNull(true);
        assertNull(longUtils.compute());
    }

    @Test
    void shouldReturnZero_WhenInvalidNumberIsProvidedWithReturnZero() {
        LongUtils longUtils = LongUtils.of("invalid").returnNull(false);
        assertEquals(0L, longUtils.compute());
    }

    @Test
    void shouldThrowException_WhenInvalidNumberIsProvided() {
        LongUtils longUtils = LongUtils.of("invalid").throwsException(true);
        assertThrows(ValidationException.class, longUtils::compute);
    }
}