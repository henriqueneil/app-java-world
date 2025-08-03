package com.henriqueneil.world.exceptions;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import static org.springframework.http.ResponseEntity.*;

@Slf4j
@RestControllerAdvice
public class RestExceptionHandler extends ResponseEntityExceptionHandler {

    /**
     * The {@link ValidationException} handler for errors in which the client is sending the wrong data.
     *
     * @param exception The exception that has been thrown.
     * @param request   The request that generated that exception.
     * @return ResponseEntity
     */
    @ExceptionHandler(value = {ValidationException.class})
    public ResponseEntity<Void> handleBadRequest(final RuntimeException exception, final WebRequest request) {
        log.error("ValidationException", exception);
        return ResponseEntity.badRequest().headers(this.getDefaultHeaders()).build();
    }

    /**
     * The {@link SecurityException} handler for errors related to security.
     *
     * @param exception The exception that has been thrown.
     * @param request   The request that generated that exception.
     * @return ResponseEntity
     */
    @ExceptionHandler(value = {java.lang.SecurityException.class})
    public ResponseEntity<Void> handleSecurity(final SecurityException exception, final WebRequest request) {
        log.error("SecurityException", exception);
        return status(exception.getType().getCode()).headers(this.getDefaultHeaders()).build();
    }

    /**
     * The {@link NotFoundException} handler for errors when a resource cannot be found in the database.
     *
     * @param exception The exception that has been thrown.
     * @param request   The request that generated that exception.
     * @return ResponseEntity
     */
    @ExceptionHandler(value = {NotFoundException.class})
    public ResponseEntity<Void> handleNotFound(final NotFoundException exception, final WebRequest request) {
        log.error("NotFoundException", exception);
        return notFound().headers(this.getDefaultHeaders()).build();
    }

    /**
     * The {@link ConflictException} handler is used for requests that contain inconsistency in their values.
     *
     * @param exception The exception that has been thrown.
     * @param request   The request that generated that exception
     * @return ResponseEntity
     */
    @ExceptionHandler(value = {ConflictException.class})
    public ResponseEntity<Void> handleConflict(final ConflictException exception, final WebRequest request) {
        log.error("ConflictException", exception);
        return status(exception.getCode()).headers(this.getDefaultHeaders()).build();
    }

    /**
     * The {@link TechnicalException} handler for internal server errors which is an unexpected error during
     * any execution in the application. All exceptions must end up here if they are not expected. Otherwise, the
     * {@link RuntimeException} block will handle it if there was not handling of such error before.
     *
     * @param exception The exception that has been thrown.
     * @param request   The request that generated the exception
     * @return ResponseEntity
     */
    @ExceptionHandler(value = {TechnicalException.class})
    public ResponseEntity<Error> handleInternalServerError(final TechnicalException exception, final WebRequest request) {
        log.error("TechnicalException", exception);
        return status(exception.getCode()).headers(this.getDefaultHeaders()).build();
    }

    /**
     * This exception handler captures all exception that are not being handled in the code and are thrown
     * at runtime. Note that this handler will only be called if there is no other better match.
     *
     * @param exception The {@link RuntimeException} that has not been handled and was thrown at runtime.
     * @param request   The request that caused the exception
     * @return ResponseEntity
     */
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Error> handleException(final RuntimeException exception, final WebRequest request) {
        log.error("Unexpected exception not caught.", exception);
        return internalServerError().headers(this.getDefaultHeaders()).build();
    }

    /**
     * Returns the default headers which sets:
     * - Content Type: application/json
     *
     * @return HttpHeaders The HTTP Headers to be returned.
     */
    private HttpHeaders getDefaultHeaders() {
        var headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        return headers;
    }
}
