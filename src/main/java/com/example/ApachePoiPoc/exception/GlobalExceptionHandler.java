package com.example.ApachePoiPoc.exception;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.support.MissingServletRequestPartException;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<?> handleRuntimeException(
            RuntimeException ex) {

        return ResponseEntity
                .badRequest()
                .body(Map.of(
                        "success", false,
                        "message", ex.getMessage()
                ));
    }


    @ExceptionHandler(MissingServletRequestPartException.class)
    public ResponseEntity<?> handleMissingFile(
            MissingServletRequestPartException ex) {

        return ResponseEntity
                .badRequest()
                .body(Map.of(
                        "success", false,
                        "message", "Required request part 'file' is missing"
                ));
    }


}
