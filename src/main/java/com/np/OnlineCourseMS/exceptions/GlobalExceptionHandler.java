package com.np.OnlineCourseMS.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNameNotFoundException.class)
    public ResponseEntity<String> userNameNotFound(UserNameNotFoundException unf){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(unf.getMessage());
    }
}
