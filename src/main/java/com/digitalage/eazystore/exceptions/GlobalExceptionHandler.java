package com.digitalage.eazystore.exceptions;


import com.digitalage.eazystore.common.Response;
import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
@Hidden
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Response<?>> handleGlobalException(Exception ex){
          Response<?> response = Response.builder()
                  .message(ex.getMessage())
                  .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                  .build();
          return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
