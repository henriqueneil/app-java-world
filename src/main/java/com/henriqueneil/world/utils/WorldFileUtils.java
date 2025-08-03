package com.henriqueneil.world.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.henriqueneil.world.exceptions.TechnicalException;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;

public class WorldFileUtils {

    private static final ObjectMapper MAPPER = createMapper();
    private static final String FILE_PATH = "/Users/henriqueneil/git/henriqueneil/github/app-java-world/src/main/resources/data/";

    private WorldFileUtils() {
    }

    private static ObjectMapper createMapper() {

        var mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.configure(SerializationFeature.INDENT_OUTPUT, true);
        mapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, true);
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        return mapper;
    }

    public static <T> T fromJson(final String fileName, Class<T> clazz) {
        try {
            return MAPPER.readValue(readFile(fileName), clazz);
        } catch (JsonProcessingException e) {
            throw new TechnicalException("Error parsing file", e);
        }
    }

    public static String readFile(final String fileName) {
        try {
            var path = Path.of(FILE_PATH, fileName);
            return Files.readString(path.toAbsolutePath(), Charset.defaultCharset());
        } catch (IOException e) {
            throw new TechnicalException("Error reading file", e);
        }
    }
}
