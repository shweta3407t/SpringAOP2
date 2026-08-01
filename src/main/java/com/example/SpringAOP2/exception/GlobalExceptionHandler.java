package com.example.SpringAOP2.exception;


import com.example.SpringAOP2.dto.MethodArgumentNotValidExceptionDTO;
import com.example.SpringAOP2.dto.ValidateExceptionResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;


public class GlobalExceptionHandler {


    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ValidateExceptionResponse> handleRuntimeException(RuntimeException e, HttpServletRequest request) {

        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;

        ValidateExceptionResponse validateExceptionResponse = new ValidateExceptionResponse(

                request.getRequestURI(),
                status.value(),
                HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                e.getMessage(),
                LocalDateTime.now()

        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(validateExceptionResponse);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ValidateExceptionResponse> handleException(Exception e, HttpServletRequest request) {

        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;

        ValidateExceptionResponse validateExceptionResponse = new ValidateExceptionResponse(

                request.getRequestURI(),
                status.value(),
                HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                e.getMessage(),
                LocalDateTime.now()

        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(validateExceptionResponse);
    }


    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ValidateExceptionResponse> handleResourceNotFoundException(ResourceNotFoundException e, HttpServletRequest request) {

        HttpStatus status = HttpStatus.NOT_FOUND;

        ValidateExceptionResponse validateExceptionResponse = new ValidateExceptionResponse(

                request.getRequestURI(),
                status.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                e.getMessage(),
                LocalDateTime.now()

        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(validateExceptionResponse);
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ValidateExceptionResponse> handleDuplicateResourceException(DuplicateResourceException e, HttpServletRequest request) {

        HttpStatus status = HttpStatus.FORBIDDEN;

        ValidateExceptionResponse validateExceptionResponse = new ValidateExceptionResponse(

                request.getRequestURI(),
                status.value(),
                HttpStatus.FORBIDDEN.getReasonPhrase(),
                e.getMessage(),
                LocalDateTime.now()

        );
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(validateExceptionResponse);
    }




    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<MethodArgumentNotValidExceptionDTO> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException e, HttpServletRequest request) {


        Map<String , String > errorField=new HashMap<>();

        e.getBindingResult().
                getFieldErrors()
                .forEach((error)->
                        errorField.put(error.getField() , error.getDefaultMessage()));

        HttpStatus status = HttpStatus.FORBIDDEN;


        MethodArgumentNotValidExceptionDTO methodArgumentNotValidException=
                new MethodArgumentNotValidExceptionDTO(
                        request.getRequestURI(),
                        status.value(),
                        HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                        e.getMessage(),
                        LocalDateTime.now(),
                        errorField
                );


        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(methodArgumentNotValidException);
    }

}
