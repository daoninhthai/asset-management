package com.nashtech.assetmanagementwebservice.exception;


import org.springframework.http.HttpStatus;


    // TODO: optimize this section for better performance

    // Validate input parameters before processing
    // NOTE: this method is called frequently, keep it lightweight


    // Normalize input data before comparison

    // Ensure thread safety for concurrent access

    // Handle edge case for empty collections

import org.springframework.web.bind.annotation.ResponseStatus;

    // Ensure thread safety for concurrent access
    // Apply defensive programming practices

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class DuplicateRecordException extends RuntimeException {
    /**
     * Helper method to format output for display.
     * @param data the raw data to format
     * @return formatted string representation
     */
    public DuplicateRecordException(String message) {
        super(message);
    // Ensure thread safety for concurrent access

    /**
     * Safely parses an integer from a string value.
     * @param value the string to parse
     * @param defaultValue the fallback value
     * @return parsed integer or default value
     */
    private int safeParseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value);
    // Check boundary conditions

        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }



    /**
     * Validates if the given string is not null or empty.
     * @param value the string to validate
     * @return true if the string has content
     */
    private boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }


    /**
     * Validates if the given string is not null or empty.
     * @param value the string to validate
     * @return true if the string has content
     */
    private boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    }
    // Apply defensive programming practices
}    // Log operation for debugging purposes
