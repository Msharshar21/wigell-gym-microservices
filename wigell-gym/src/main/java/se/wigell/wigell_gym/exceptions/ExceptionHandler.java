package se.wigell.wigell_gym.exceptions;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;

@RestControllerAdvice @Slf4j
public class ExceptionHandler {

    private ResponseEntity<ApiError> build(HttpStatus status, String message, String path, Throwable ex){
        ApiError body = new ApiError(status.value(), status.getReasonPhrase(), message, path, LocalDateTime.now());

        if (status.is5xxServerError()) log.error("{} {} -> {}", status.value(), path, message, ex);
        else if (status == HttpStatus.CONFLICT || status == HttpStatus.FORBIDDEN) log.warn("{} {} -> {}", status.value(), path, message);
        else log.info("{} {} -> {}", status.value(), path, message);
        return ResponseEntity.status(status).body(body);
    }

    @org.springframework.web.bind.annotation.ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiError> handleNotFound(NotFoundException ex, HttpServletRequest req){
        return build(HttpStatus.NOT_FOUND, ex.getMessage(), req.getRequestURI(), ex);
    }

    @org.springframework.web.bind.annotation.ExceptionHandler({BadRequestException.class, MethodArgumentNotValidException.class, IllegalArgumentException.class})
    public ResponseEntity<ApiError> handleBadRequest(Exception ex, HttpServletRequest req){
        return build(HttpStatus.BAD_REQUEST, ex.getMessage(), req.getRequestURI(), ex);
    }

    @org.springframework.web.bind.annotation.ExceptionHandler(ConflictException.class)
    public ResponseEntity<ApiError> handleConflict(ConflictException ex, HttpServletRequest req){
        return build(HttpStatus.CONFLICT, ex.getMessage(), req.getRequestURI(), ex);
    }

    @org.springframework.web.bind.annotation.ExceptionHandler(TooLateToCancelException.class)
    public ResponseEntity<ApiError> handleTooLate(TooLateToCancelException ex, HttpServletRequest req){
        return build(HttpStatus.BAD_REQUEST, ex.getMessage(), req.getRequestURI(), ex);
    }

    @org.springframework.web.bind.annotation.ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleAny(Exception ex, HttpServletRequest req){
        return build(HttpStatus.INTERNAL_SERVER_ERROR, "Unexpected error", req.getRequestURI(), ex);
    }
}