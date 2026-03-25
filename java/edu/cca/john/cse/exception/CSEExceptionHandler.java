package edu.cca.john.cse.exception;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class CSEExceptionHandler {
	@ExceptionHandler(CourseNotFoundException.class)
	public ResponseEntity<CSEErrorMessage> handleCourseNotFoundException(
			CourseNotFoundException ex,WebRequest req){
		CSEErrorMessage errorMsg = new CSEErrorMessage(
				HttpStatus.NOT_FOUND.value(), new Date(), ex.getMessage(), req.getDescription(false));
		return new ResponseEntity<>(errorMsg,HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(UserAlreadyExistsException.class)
	public ResponseEntity<CSEErrorMessage> handleUserAlreadyExistsException(UserAlreadyExistsException ex,WebRequest req){
		CSEErrorMessage errorMsg = new CSEErrorMessage(
				HttpStatus.CONFLICT.value(), new Date(), ex.getMessage(), req.getDescription(false));
		return new ResponseEntity<>(errorMsg,HttpStatus.CONFLICT);
	}
	@ExceptionHandler(EnrollmentNotFoundException.class)
	public ResponseEntity<CSEErrorMessage> handleEnrollmentNotFoundException(
			EnrollmentNotFoundException ex,WebRequest req){
		CSEErrorMessage errorMsg = new CSEErrorMessage(
				HttpStatus.NOT_FOUND.value(),new Date(),ex.getMessage(),req.getDescription(false));
		return new ResponseEntity<>(errorMsg,HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<CSEErrorMessage> handleUserNotFoundException(
			UserNotFoundException ex,WebRequest req){
		CSEErrorMessage errorMsg = new CSEErrorMessage(
				HttpStatus.NOT_FOUND.value(), new Date(), ex.getMessage(), req.getDescription(false));
		return new ResponseEntity<>(errorMsg,HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(BadCredentialsException.class)
	public ResponseEntity<CSEErrorMessage> handleInvalidCredentialsException(
			BadCredentialsException ex,WebRequest req){
		CSEErrorMessage errorMsg = new CSEErrorMessage(
				HttpStatus.UNAUTHORIZED.value(),new Date(),ex.getMessage(),req.getDescription(false));
		return new ResponseEntity<>(errorMsg,HttpStatus.UNAUTHORIZED);
	}
}
