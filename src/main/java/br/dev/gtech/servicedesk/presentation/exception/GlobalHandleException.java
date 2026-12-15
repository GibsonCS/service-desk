package br.dev.gtech.servicedesk.presentation.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

import br.dev.gtech.servicedesk.domain.exception.BusinessException;
import br.dev.gtech.servicedesk.domain.exception.ConflictException;
import br.dev.gtech.servicedesk.domain.exception.NotFoundException;

@RestControllerAdvice
public class GlobalHandleException {

    @ExceptionHandler(NotFoundException.class)
    public ProblemDetail handleNotFound(NotFoundException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(ConflictException.class)
    public ProblemDetail handleConflict(ConflictException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(BusinessException.class)
    public ProblemDetail handleBusinessException(BusinessException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.UNPROCESSABLE_CONTENT, ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleArgumentNotValidException(MethodArgumentNotValidException ex) {

        ProblemDetail problemDetail = ProblemDetail
                .forStatusAndDetail(
                        HttpStatus.UNPROCESSABLE_CONTENT,
                        ex.getFieldError().getDefaultMessage()
                );

        problemDetail.setProperty("timestamp", Instant.now());

        return problemDetail;
    }
}
