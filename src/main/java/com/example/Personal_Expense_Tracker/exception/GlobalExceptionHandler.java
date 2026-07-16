package com.example.Personal_Expense_Tracker.exception;

import com.example.Personal_Expense_Tracker.dto.ResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseDto handleValidationException(MethodArgumentNotValidException ex) {
        return new ResponseDto(HttpStatus.BAD_REQUEST, null, ex.getMessage(), LocalTime.now());
    }

    @ExceptionHandler(Exception.class)
    public ResponseDto handleGenericException(Exception ex) {
        return new ResponseDto(HttpStatus.INTERNAL_SERVER_ERROR, null, ex.getMessage(), LocalTime.now());
    }
}
