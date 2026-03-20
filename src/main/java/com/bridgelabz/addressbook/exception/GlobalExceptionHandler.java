package com.bridgelabz.addressbook.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	@ResponseBody
	public Map<String,String> handleValidationException(MethodArgumentNotValidException ex){
		
		Map<String,String>errors=new HashMap<>();
		
		for(FieldError error:ex.getBindingResult().getFieldErrors()) {
			
			errors.put(error.getField(),error.getDefaultMessage());
		}
		return errors;
	}
}
