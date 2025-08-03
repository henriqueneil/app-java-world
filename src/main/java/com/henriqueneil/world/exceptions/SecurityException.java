package com.henriqueneil.world.exceptions;

import com.henriqueneil.world.enums.SecurityExceptionType;
import lombok.Getter;

import static com.henriqueneil.world.enums.SecurityExceptionType.SECURITY;

@Getter
public class SecurityException extends RuntimeException {

    private final com.henriqueneil.world.enums.SecurityExceptionType type;

    public SecurityException(final String message) {
        super(message);
        this.type = SECURITY;
    }

    public SecurityException(final String message, final Throwable cause) {
        super(message, cause);
        this.type = SECURITY;
    }

    public SecurityException(final String message, final SecurityExceptionType type) {
        super(message);
        this.type = type;
    };
}
