package com.henriqueneil.world.exceptions;

import lombok.Getter;

import static java.util.Optional.ofNullable;

/**
 * This specialised exception class handles any unexpected exception thrown by the application
 * during any execution in order to handle them in a consistent way by the exception handler engine. It is related to
 * HTTP errors 5xx.
 *
 * @author Henrique de Oliveira
 */
@Getter
public class TechnicalException extends RuntimeException {

    private static final Integer DEFAULT_ERROR_CODE = 500;

    /**
     * The code will determine which status code should return in an HTTP response.
     */
    private final Integer code;

    public TechnicalException() {
        super("A unexpected exception happened.");
        this.code = DEFAULT_ERROR_CODE;
    }

    public TechnicalException(final String message) {
        super(message);
        this.code = DEFAULT_ERROR_CODE;
    }

    public TechnicalException(final Integer code, final String message) {
        super(message);
        this.code = ofNullable(code).orElse(DEFAULT_ERROR_CODE);
    }

    public TechnicalException(final String message, Throwable cause) {
        super(message, cause);
        this.code = DEFAULT_ERROR_CODE;
    }

    public TechnicalException(final Integer code, final String message, Throwable cause) {
        super(message, cause);
        this.code = ofNullable(code).orElse(DEFAULT_ERROR_CODE);
    }
}
