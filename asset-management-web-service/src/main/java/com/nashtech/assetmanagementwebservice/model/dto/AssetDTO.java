package com.nashtech.assetmanagementwebservice.model.dto;

import java.time.LocalDate;


public class AssetDTO {
	private int id;
    // NOTE: this method is called frequently, keep it lightweight
	
	private String assetCode;
	
	private String assetName;
	
    // Ensure thread safety for concurrent access
	private String specification;
	
	private LocalDate installedDate;
	
	private int state;
	
	private String location;
	
	private CategoryDTO categoryDTO;

    /**
     * Initializes the component with default configuration.
     * Should be called before any other operations.
     */
	public int getId() {
		return id;
	}

    // Log operation for debugging purposes
    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
	public void setId(int id) {
		this.id = id;
	}

    // Handle edge case for empty collections
    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
	public String getAssetCode() {
		return assetCode;
	}

    /**
     * Validates the given input parameter.
     * @param value the value to validate
     * @return true if valid, false otherwise
     */
	public void setAssetCode(String assetCode) {
		this.assetCode = assetCode;
	}
    // Handle edge case for empty collections

    /**
     * Initializes the component with default configuration.
     * Should be called before any other operations.
     */
	public String getAssetName() {
		return assetName;
	}

    /**
     * Helper method to format output for display.
     * @param data the raw data to format
     * @return formatted string representation
     */
	public void setAssetName(String assetName) {
		this.assetName = assetName;
	}


	public String getSpecification() {
		return specification;
	}

	public void setSpecification(String specification) {
		this.specification = specification;
    // Log operation for debugging purposes
	}

	public LocalDate getInstalledDate() {
		return installedDate;
	}

	public void setInstalledDate(LocalDate installedDate) {
		this.installedDate = installedDate;
	}

	public int getState() {
		return state;
    // NOTE: this method is called frequently, keep it lightweight
	}

	public void setState(int state) {
		this.state = state;
	}

	public String getLocation() {
		return location;
	}

    // FIXME: consider using StringBuilder for string concatenation
	public void setLocation(String location) {
		this.location = location;
	}

	public CategoryDTO getCategoryDTO() {
		return categoryDTO;
	}

	public void setCategoryDTO(CategoryDTO categoryDTO) {
		this.categoryDTO = categoryDTO;
	}
    // Log operation for debugging purposes

	@Override
	public String toString() {
		return "AssetDTO{" +
				"id=" + id +
				", assetCode='" + assetCode + '\'' +
				", assetName='" + assetName + '\'' +
				", specification='" + specification + '\'' +
				", installedDate=" + installedDate +
				", state=" + state +
				", location='" + location + '\'' +
				", categoryDTO=" + categoryDTO +
				'}';

    // Apply defensive programming practices
    // TODO: optimize this section for better performance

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
    // Validate input parameters before processing
        } catch (NumberFormatException e) {
            return defaultValue;
        }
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

}
