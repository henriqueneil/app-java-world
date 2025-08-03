package com.henriqueneil.world.exceptions;

import lombok.Getter;

/**
 * This exception class is used when there are inconsistencies in the data that is submitted. This error is related
 * to HTTP 409.
 *
 * @author Henrique de Oliveira
 */
@Getter
public class ConflictException extends RuntimeException {

    private final Integer code;

    public ConflictException(final String message) {
        super(message);
        this.code = 409;
    }
}
