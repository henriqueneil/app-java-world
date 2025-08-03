package com.henriqueneil.world.enums;

import lombok.Getter;

@Getter
public enum SecurityExceptionType {
    SECURITY(401, "Security"),
    AUTHENTICATION(401, "Authentication"),
    AUTHORISATION(403, "Authorization"),
    INVALID_TOKEN(403, "Invalid Token"),
    EXPIRED_TOKEN(403, "Expired Token");

    private final Integer code;
    private final String type;

    SecurityExceptionType(final Integer code, final String type) {
        this.code = code;
        this.type = type;
    }
}
