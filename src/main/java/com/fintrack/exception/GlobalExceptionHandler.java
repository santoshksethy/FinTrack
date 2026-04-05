package com.fintrack.exception;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // ✅ Validation
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> handleValidationException(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) throws MethodArgumentNotValidException {

        if (isSwagger(request)) throw ex;

        Map<String, String> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .collect(Collectors.toMap(
                        e -> e.getField(),
                        e -> e.getDefaultMessage(),
                        (msg1, msg2) -> msg1
                ));

        Map<String, Object> response = new HashMap<>();
        response.put("status", 400);
        response.put("errors", errors);

        return response;
    }

    // ✅ Not Found
    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleNotFound(
            ResourceNotFoundException ex,
            HttpServletRequest request) {

        if (isSwagger(request)) throw ex;

        return Map.of(
                "status", "404",
                "error", ex.getMessage()
        );
    }

    // ✅ Illegal
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleIllegal(
            IllegalArgumentException ex,
            HttpServletRequest request) {

        if (isSwagger(request)) throw ex;

        return Map.of(
                "status", "400",
                "error", ex.getMessage()
        );
    }

    // ✅ Generic
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Map<String, String> handleGeneral(
            Exception ex,
            HttpServletRequest request) throws Exception {

        if (isSwagger(request)) throw ex;

        ex.printStackTrace();

        return Map.of(
                "status", "500",
                "error", "Something went wrong"
        );
    }

    // 🔥 CORE FIX
    private boolean isSwagger(HttpServletRequest request) {
        String path = request.getRequestURI();
        return path.contains("/v3/api-docs") ||
               path.contains("/swagger") ||
               path.contains("/swagger-ui");
    }
}