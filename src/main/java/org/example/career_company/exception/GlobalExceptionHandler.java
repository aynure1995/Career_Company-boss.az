package org.example.career_company.exception;

import lombok.extern.slf4j.Slf4j;
import org.example.career_company.dto.response.BaseResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;


@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {


    @ExceptionHandler({AuthenticationException.class, BadCredentialsException.class})
    public ResponseEntity<BaseResponseDto<Void>> handleAuthentication(Exception ex) {
        log.warn("Giriş uğursuzdur: {}", ex.getMessage());

        BaseResponseDto<Void> response = new BaseResponseDto<>();
        response.setSuccess(false);
        response.setMessage("İstifadəçi adı və ya şifrə səhvdir!");
        response.setTimestamp(LocalDateTime.now());

        return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
    }


    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<BaseResponseDto<Void>> handleAccessDenied(AccessDeniedException ex) {
        log.warn("Giriş qadağandır: {}", ex.getMessage());

        BaseResponseDto<Void> response = new BaseResponseDto<>();
        response.setSuccess(false);
        response.setMessage("Bu əməliyyat üçün səlahiyyətiniz yoxdur!");
        response.setTimestamp(LocalDateTime.now());

        return new ResponseEntity<>(response, HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler({RuntimeException.class, UsernameNotFoundException.class})
    public ResponseEntity<BaseResponseDto<Void>> handleNotFound(RuntimeException ex) {
        log.error("Resurs tapılmadı: {}", ex.getMessage());

        BaseResponseDto<Void> response = new BaseResponseDto<>();
        response.setSuccess(false);
        response.setMessage(ex.getMessage());
        response.setTimestamp(LocalDateTime.now());

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<BaseResponseDto<Map<String, String>>> handleValidationException(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );

        BaseResponseDto<Map<String, String>> response = new BaseResponseDto<>();
        response.setSuccess(false);
        response.setMessage("Validasiya xətası!");
        response.setData(errors);
        response.setTimestamp(LocalDateTime.now());

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<BaseResponseDto<Void>> handleGeneral(Exception ex) {
        log.error("Sistem xətası: ", ex);

        BaseResponseDto<Void> response = new BaseResponseDto<>();
        response.setSuccess(false);
        response.setMessage("Daxili server xətası baş verdi: " + ex.getMessage());
        response.setTimestamp(LocalDateTime.now());

        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
