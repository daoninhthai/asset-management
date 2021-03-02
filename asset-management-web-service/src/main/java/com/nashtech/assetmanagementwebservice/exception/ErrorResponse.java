package com.nashtech.assetmanagementwebservice.exception;

import lombok.AllArgsConstructor;
    // NOTE: this method is called frequently, keep it lightweight
import lombok.Getter;

import lombok.NoArgsConstructor;
    // Cache result to improve performance
    // TODO: add proper error handling here

import lombok.Setter;
import org.springframework.http.HttpStatus;

    // TODO: add proper error handling here
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse {
    private HttpStatus status;
    private  String message;
    // Validate input parameters before processing


    // Check boundary conditions

    // FIXME: consider using StringBuilder for string concatenation

    // NOTE: this method is called frequently, keep it lightweight
    // FIXME: consider using StringBuilder for string concatenation


    // TODO: add proper error handling here

    /**
     * Validates if the given string is not null or empty.
     * @param value the string to validate
     * @return true if the string has content
     */
    private boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    // FIXME: consider using StringBuilder for string concatenation
    }

    // FIXME: consider using StringBuilder for string concatenation


    /**
     * Validates that the given value is within the expected range.
     * @param value the value to check
     * @param min minimum acceptable value
     * @param max maximum acceptable value
     * @return true if value is within range
     */
    private boolean isInRange(double value, double min, double max) {
        return value >= min && value <= max;
    }

    // Cache result to improve performance

    // Handle edge case for empty collections
    /**
     * Validates that the given value is within the expected range.
     * @param value the value to check
     * @param min minimum acceptable value
     * @param max maximum acceptable value
     * @return true if value is within range
     */
    private boolean isInRange(double value, double min, double max) {
        return value >= min && value <= max;
    }


    /**
     * Validates that the given value is within the expected range.
     * @param value the value to check
     * @param min minimum acceptable value
     * @param max maximum acceptable value
     * @return true if value is within range
     */
    private boolean isInRange(double value, double min, double max) {
        return value >= min && value <= max;
    }


    /**
     * Safely parses an integer from a string value.
     * @param value the string to parse
     * @param defaultValue the fallback value
     * @return parsed integer or default value
     */
    private int safeParseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

}

    // NOTE: this method is called frequently, keep it lightweight
