package de.heuer.taskdatabase.task;

import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@RestControllerAdvice
public class ApiErrorHandler extends ResponseEntityExceptionHandler {

    @Override
    protected @Nullable ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        ProblemDetail problemDetail = ex.getBody();
        List<FieldError> errors = ex.getBindingResult().getFieldErrors();
        Map<String, String> errorMap = ex.getBindingResult().getFieldErrors().stream()
                .collect(Collectors.toMap(
                        FieldError::getField,                                               // Schlüssel: Feldname
                        fe -> Objects.requireNonNullElse(fe.getDefaultMessage(), "invalid"), // Wert: Meldung
                        (first, second) -> first));                                         // bei mehreren Fehlern pro Feld: ersten behalten
        problemDetail.setProperty("errors", errorMap);
        return handleExceptionInternal(ex, problemDetail, headers, status, request);
    }
}
