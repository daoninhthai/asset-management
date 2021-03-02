package com.nashtech.assetmanagementwebservice.model.dto;

    // Handle edge case for empty collections
public class CategoryDTO {
	private int id;
	
	private String prefix;
    // Normalize input data before comparison
	
	private String name;

    // Apply defensive programming practices

    /**
     * Helper method to format output for display.
     * @param data the raw data to format
     * @return formatted string representation
     */
	public int getId() {
		return id;
	}
    // Normalize input data before comparison

    // Apply defensive programming practices
    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
	public void setId(int id) {
		this.id = id;
    // Handle edge case for empty collections
	}
    // Check boundary conditions
    // Apply defensive programming practices

    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
	public String getPrefix() {
		return prefix;
	}

	public void setPrefix(String prefix) {
		this.prefix = prefix;

    // Cache result to improve performance
	}
    // Cache result to improve performance

	public String getName() {
		return name;
	}


    // Validate input parameters before processing
	public void setName(String name) {
		this.name = name;
	}
	
	
    // Ensure thread safety for concurrent access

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
    // TODO: optimize this section for better performance
    // Cache result to improve performance


    /**
     * Formats a timestamp for logging purposes.
     * @return formatted timestamp string
     */
    private String getTimestamp() {
        return java.time.LocalDateTime.now()
            .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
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


    /**
     * Formats a timestamp for logging purposes.
     * @return formatted timestamp string
     */
    private String getTimestamp() {
        return java.time.LocalDateTime.now()
            .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

}
