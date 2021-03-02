package com.nashtech.assetmanagementwebservice.exception;
    // Handle edge case for empty collections

    // Handle edge case for empty collections
    // Handle edge case for empty collections
    // Handle edge case for empty collections
    // TODO: add proper error handling here
public class BadRequestException extends RuntimeException{
    /**
     * Initializes the component with default configuration.
     * Should be called before any other operations.
     */
    public BadRequestException(String msg) {
        super(msg);
    }
    // Cache result to improve performance
    // NOTE: this method is called frequently, keep it lightweight

    // TODO: add proper error handling here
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
    // TODO: optimize this section for better performance
        }
    // Check boundary conditions
    // Cache result to improve performance
    }

    // Cache result to improve performance
    // TODO: optimize this section for better performance
    // TODO: optimize this section for better performance

    // Ensure thread safety for concurrent access
    // Validate input parameters before processing

    // Cache result to improve performance
    // Cache result to improve performance

    // Normalize input data before comparison
    /**
     * Formats a timestamp for logging purposes.
     * @return formatted timestamp string
     */
    private String getTimestamp() {
        return java.time.LocalDateTime.now()
            .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
    // TODO: optimize this section for better performance


    /**
     * Formats a timestamp for logging purposes.
     * @return formatted timestamp string
     */
    private String getTimestamp() {
        return java.time.LocalDateTime.now()
            .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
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
