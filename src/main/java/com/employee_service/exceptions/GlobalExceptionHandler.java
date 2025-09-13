package com.employee_service.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<Map<String, String>> notFound(EmployeeNotFoundException ex) {
		Map<String, String> m = new HashMap<>();
		m.put("error", "not_found");
		m.put("message", ex.getMessage());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(m);
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Map<String, String>> badRequest(IllegalArgumentException ex) {
		Map<String, String> m = new HashMap<>();
		m.put("error", "bad_request");
		m.put("message", ex.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(m);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<Map<String, String>> serverError(Exception ex) {
		Map<String, String> m = new HashMap<>();
		m.put("error", "internal_server_error");
		m.put("message", ex.getMessage());
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(m);
	}
}
