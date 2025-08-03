package com.henriqueneil.world.utils;

import com.henriqueneil.world.exceptions.ValidationException;

public class LongUtils {

    private final String number;
    private boolean throwException = false;
    private boolean returnNull = true;

    private LongUtils(String number) {
        this.number = number;
    }

    public static LongUtils of(String number) {
        return new LongUtils(number);
    }

    public LongUtils throwsException(boolean throwException) {
        this.throwException = throwException;
        return this;
    }

    public LongUtils returnNull(boolean returnNull) {
        this.returnNull = returnNull;
        return this;
    }

    public Long compute() {
        try {
            return Long.parseLong(number);
        } catch (NumberFormatException e) {
            if (throwException) {
                throw new ValidationException(String.format("Number '%s' cannot be formatted", this.number));
            }
            return returnNull ? null : 0L;
        }
    }
}
