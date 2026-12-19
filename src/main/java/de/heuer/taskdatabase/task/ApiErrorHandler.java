package de.heuer.taskdatabase.task;

import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@RestControllerAdvice
public class ApiErrorHandler extends ResponseEntityExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(ApiErrorHandler.class);

    @Override
    protected @Nullable ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        ProblemDetail problemDetail = ex.getBody();
        Map<String, String> errorMap = ex.getBindingResult().getFieldErrors().stream()
                .collect(Collectors.toMap(
                        FieldError::getField,                                               // Schlüssel: Feldname
                        fe -> Objects.requireNonNullElse(fe.getDefaultMessage(), "invalid"), // Wert: Meldung
                        (first, second) -> first));                                         // bei mehreren Fehlern pro Feld: ersten behalten
        problemDetail.setProperty("errors", errorMap);
        return handleExceptionInternal(ex, problemDetail, headers, status, request);
    }


    @ExceptionHandler(TaskNotFoundException.class)
    private ResponseEntity<Object> handleTaskNotFoundException(TaskNotFoundException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request){
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        return handleExceptionInternal(ex, problemDetail, headers, status, request);
    }


    @ExceptionHandler(DataIntegrityViolationException.class)
    private ResponseEntity<Object> handleDataIntegrityViolationException(DataIntegrityViolationException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request){
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, "Data integrity violation");
        //logger.atError();
        return handleExceptionInternal(ex, problemDetail, headers, status, request);
    }
}
