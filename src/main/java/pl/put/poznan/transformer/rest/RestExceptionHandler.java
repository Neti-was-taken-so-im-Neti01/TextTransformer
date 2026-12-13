
package pl.put.poznan.transformer.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * Klasa odpowiedzialna za zwracanie błędów.
 */

@RestControllerAdvice
public class RestExceptionHandler {

    private static final Logger logger =
            LoggerFactory.getLogger(RestExceptionHandler.class);

    /**
     * Nieznana transformacja lub nieprawidłowe argumenty.
     * HTTP 400.
     * @param exception zgłoszony wyjątek
     * @return odpowiedź HTTP 400
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleIllegalArgument(
            IllegalArgumentException exception) {

        return createResponse(
                HttpStatus.BAD_REQUEST,
                exception.getMessage()
        );
    }

    /**
     * Nieoczekiwany błąd serwera.
     * HTTP 500.
     * @param exception zgłoszony wyjątek
     * @return odpowiedź HTTP 500
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGeneralException(
            Exception exception) {

        logger.error("Nieoczekiwany błąd serwera", exception);

        return createResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Wystąpił nieoczekiwany błąd serwera."
        );
    }

    /**
     * Wspólna metoda generująca odpowiedź JSON.
     */
    private ResponseEntity<Map<String, Object>> createResponse(
            HttpStatus status,
            String message) {

        Map<String, Object> response = new HashMap<>();

        response.put("status", status.value());
        response.put("error", status.getReasonPhrase());
        response.put("message", message);

        return ResponseEntity
                .status(status)
                .body(response);
    }
}