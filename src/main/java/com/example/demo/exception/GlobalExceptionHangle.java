package com.example.demo.exception;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

//import jdk.internal.org.xml.sax.ErrorHandler;

@RestControllerAdvice
public class GlobalExceptionHangle {

	@ExceptionHandler(MovieNotFoundException.class)
	public ResponseEntity<ErrorResponse> hadleMovieNotFound(MovieNotFoundException ex){
		ErrorResponse error = new ErrorResponse(LocalDateTime.now(),HttpStatus.NOT_FOUND.value(), "Not FOUND", ex.getMessage());
		
		return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);	
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> handleValidationError(MethodArgumentNotValidException ex){
		
		String message = ex.getBindingResult()
		.getFieldErrors()
		.stream()
		.map(er->er.getField()+" : "+er.getDefaultMessage())
		.collect(Collectors.joining());
		ErrorResponse error = new ErrorResponse(LocalDateTime.now(),HttpStatus.BAD_REQUEST.value(),"Validation Error",message);
		return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
	}
	
	public ResponseEntity<ErrorResponse> handleGenerics(Exception ex){
		ErrorResponse error = new ErrorResponse(LocalDateTime.now(),HttpStatus.INTERNAL_SERVER_ERROR.value(),"INTERNAL_SERVER_ERROR",ex.getMessage());
		return new ResponseEntity<>(error,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	
}
