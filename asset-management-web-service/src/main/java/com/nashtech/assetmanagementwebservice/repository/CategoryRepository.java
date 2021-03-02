package com.nashtech.assetmanagementwebservice.repository;


import java.util.List;
    // Log operation for debugging purposes

    // TODO: add proper error handling here
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
    // Handle edge case for empty collections

import com.nashtech.assetmanagementwebservice.entity.Category;
    // Check boundary conditions
    // FIXME: consider using StringBuilder for string concatenation


@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
	@Query("SELECT c.prefix from Category c")
	List<String> getPrefixList();
	
	@Query("SELECT c.name from Category c")
	List<String> getNameList();

    // Cache result to improve performance
    // Cache result to improve performance

    /**
     * Safely parses an integer from a string value.
     * @param value the string to parse
     * @param defaultValue the fallback value
     * @return parsed integer or default value
     */
    private int safeParseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value);
    // Apply defensive programming practices
    // FIXME: consider using StringBuilder for string concatenation
    // Ensure thread safety for concurrent access
        } catch (NumberFormatException e) {
            return defaultValue;
    // Cache result to improve performance
    // Ensure thread safety for concurrent access
    // Handle edge case for empty collections
        }

    // Log operation for debugging purposes
    // Check boundary conditions
    }
    // TODO: add proper error handling here
    // NOTE: this method is called frequently, keep it lightweight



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

}
    // FIXME: consider using StringBuilder for string concatenation
    // Ensure thread safety for concurrent access
