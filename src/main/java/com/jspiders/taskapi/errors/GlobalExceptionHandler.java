package com.jspiders.taskapi.errors;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler(ArithmeticException.class)
    public ResponseEntity<String> arithmeticExceptionHandler(ArithmeticException ex){
        System.out.println("Handling arithmeticExceptionHandler");
        ex.printStackTrace();
        ResponseEntity<String> response = ResponseEntity.status(HttpStatus.BAD_REQUEST).body("something went wrong");
          return response;
    }
    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<String> nullPointerExceptionHandler(NullPointerException npe){
        System.out.println("Handling nullPointerExceptionHandler ");
        ResponseEntity<String> response = ResponseEntity.status(HttpStatus.BAD_REQUEST).body("something went wrong");
        return response;
    }
    @ExceptionHandler(InvalidNameException.class)
    public ResponseEntity<String> invalidNameExceptionHandler(InvalidNameException ine){
        System.out.println("Handling nullPointerExceptionHandler ");
        ResponseEntity<String> response = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ine.getMessage());
        return response;
    }
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> illegalArgumentExceptionHandler(IllegalArgumentException ex)
    {
        System.out.println("Handling illegalArgumentException");
        ex.printStackTrace();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> MethodArgumentNotValidExceptionHandler(MethodArgumentNotValidException ma){

        List<FieldError> fieldErrors=ma.getFieldErrors();
        Map<String,String> errorMap=new HashMap<>();
        for(FieldError fieldError:fieldErrors){
            errorMap.put(fieldError.getField(),fieldError.getDefaultMessage());
        }



        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorMap);
    }

    @ExceptionHandler(DuplicateUserException.class)
    public ResponseEntity<String> handleDuplicateUserException(DuplicateUserException ex)
    {
        log.error("Duplicate user ",ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<String> handleNoSuchElementException(NoSuchElementException ex)
    {
        log.error("Data not found");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("DATA NOT FOUND");
    }







}
