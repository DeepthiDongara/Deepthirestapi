package com.sathya.restapi.exceptionhandling;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class EmployeeControllerService {
	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<ApiErrorResponse> handleNotFound(EmployeeNotFoundException ex){
		ApiErrorResponse apiErrorResponse= new ApiErrorResponse();
		apiErrorResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
		apiErrorResponse.setMessage(ex.getMessage());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				             .header("error-info", "employee not found")
				             .body(apiErrorResponse);
		
	}
	@ExceptionHandler(IllegalDeptArgumentException.class)
	public ResponseEntity<ApiErrorResponse> handleIllegalDept(IllegalDeptArgumentException ex){
		ApiErrorResponse apiErrorResponse=new ApiErrorResponse();
		apiErrorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
		apiErrorResponse.setMessage(ex.getMessage());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				             .header("error-info", "Dept not found")
				             .body(apiErrorResponse);
		
	}
	 @ExceptionHandler(MethodArgumentNotValidException.class)
	    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
	        Map<String, String> errors = new HashMap<>();

	        // Collect all validation errors
	        ex.getBindingResult().getAllErrors().forEach(error -> {
	            String fieldName = ((FieldError) error).getField();
	            String message = error.getDefaultMessage();
	            errors.put(fieldName, message);
	        });

	        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
	    }


}
