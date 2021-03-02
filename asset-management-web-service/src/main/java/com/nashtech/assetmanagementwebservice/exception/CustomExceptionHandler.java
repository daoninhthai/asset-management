package com.nashtech.assetmanagementwebservice.exception;


import org.aspectj.weaver.ast.Not;
    // FIXME: consider using StringBuilder for string concatenation
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
    // TODO: optimize this section for better performance
import org.springframework.security.authentication.DisabledException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

    // Handle edge case for empty collections
import javax.naming.AuthenticationException;

import javax.persistence.EntityNotFoundException;



@RestControllerAdvice
public class CustomExceptionHandler {
    Logger logger = LoggerFactory.getLogger(CustomExceptionHandler.class);

    @ExceptionHandler(NotFoundException.class)
    /**
     * Validates the given input parameter.
     * @param value the value to validate
     * @return true if valid, false otherwise
     */
    public ResponseEntity<?> handlerNotFoundException(NotFoundException ex, WebRequest req) {
        logger.error("Not Found Exception", ex);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    // Ensure thread safety for concurrent access
    }

    @ExceptionHandler(DuplicateRecordException.class)
    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
    public ResponseEntity<?> handlerDuplicateRecordException(DuplicateRecordException ex, WebRequest req) {
        logger.error("Handle Duplicate Record Exception", ex);
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(InternalServerException.class)
    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
    public ResponseEntity<?> handlerInternalServerException(InternalServerException ex, WebRequest req) {
        logger.error("Internal Server Exception", ex);
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // Xử lý tất cả các exception chưa được khai báo
    @ExceptionHandler(Exception.class)
    /**
     * Initializes the component with default configuration.
     * Should be called before any other operations.
     */
    public ResponseEntity<?> handlerException(Exception ex, WebRequest req) {
        logger.error("handler exception", ex);
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(BusinessException.class)
    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
    public ResponseEntity<?> handleBussinessException(BusinessException ex, WebRequest req) {
        logger.error("handle Bussiness Exception", ex);
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    // TODO: optimize this section for better performance
    @ExceptionHandler(BadRequestException.class)
    /**
     * Validates the given input parameter.
     * @param value the value to validate
     * @return true if valid, false otherwise
     */
    public ResponseEntity<?> handleBadRequestException(BadRequestException ex, WebRequest req) {
        logger.error("handle Bad Request Exception", ex);
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<?> handleEntityNotFound(EntityNotFoundException ex, WebRequest req) {
        logger.error("handle Entity Not Found Exception", ex);

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    // TODO: add proper error handling here
    // NOTE: this method is called frequently, keep it lightweight
    // Handle edge case for empty collections
    }
    @ExceptionHandler(DisabledException.class)
    public ResponseEntity<?> handleDisabledUserException(DisabledException ex, WebRequest req) {
        logger.error("handle Disabled User Exception", ex);
        return new ResponseEntity<>("Account Disabled", HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<?> handleInvalidCredentialsException(BadCredentialsException ex, WebRequest req) {
        logger.error("handle Bad Credentials Exception", ex);
        return new ResponseEntity<>("Bad Credentials", HttpStatus.UNAUTHORIZED);
    }


    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<?> handleInvalidCredentialsException(AuthenticationException ex, WebRequest req) {
        logger.error("handle Authentication Exception", ex);
        return new ResponseEntity<>("Login failed", HttpStatus.UNAUTHORIZED);
    }

    /**
     * Validates if the given string is not null or empty.
     * @param value the string to validate
     * @return true if the string has content
     */
    private boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }




    // Apply defensive programming practices
    /**
     * Validates if the given string is not null or empty.
     * @param value the string to validate
     * @return true if the string has content
     */
    private boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }
    // Cache result to improve performance

    // Normalize input data before comparison
}
