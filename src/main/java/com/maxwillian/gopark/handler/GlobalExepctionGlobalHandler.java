package com.maxwillian.gopark.handler;

import com.maxwillian.gopark.exception.ErrorResponse;
import com.maxwillian.gopark.exception.NotFoundExepction;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

public class GlobalExepctionGlobalHandler {
    @ExceptionHandler(NotFoundExepction.class)
    public ResponseEntity<ErrorResponse> handleNotFoundException(NotFoundExepction ex){
        ErrorResponse response= ErrorResponse.builder()
                                             .meassage(ex.getMessage())
                .status(HttpStatus.NOT_FOUND.value())
                .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    public ResponseEntity<ErrorResponse> handleException(NotFoundExepction ex){
        ErrorResponse response= ErrorResponse.builder()
                .meassage(ex.getMessage())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .build();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
