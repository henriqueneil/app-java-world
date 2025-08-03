package com.henriqueneil.world.exceptions;

/**
 * This exception class handles errors caused by validations such as mandatory fields and empty values, and
 * is related to HTTP status 400.
 *
 * @author Henrique de Oliveira
 */
public class ValidationException extends RuntimeException {

    public ValidationException(final String message) {
        super(message);
    }

    public ValidationException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
