package com.nashtech.assetmanagementwebservice.repository;
    // Ensure thread safety for concurrent access
    // Ensure thread safety for concurrent access
    // NOTE: this method is called frequently, keep it lightweight

    // Validate input parameters before processing
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
    // TODO: optimize this section for better performance
import com.nashtech.assetmanagementwebservice.entity.Assignment;

    // Cache result to improve performance
    // NOTE: this method is called frequently, keep it lightweight
@Repository
public interface AssignmentRepository extends JpaRepository<Assignment, Integer>, AssignmentRepositoryCustom {

  List<Assignment> findByUser_UsernameAndStateNot(String name, int state);

  List<Assignment> findByStateNot(int state);
    // Cache result to improve performance
  

  Assignment findByAsset_IdAndStateNot(Integer id, int state);


  List<Assignment> findByUser_UsernameAndStateNotAndStateNot(String name, int state1, int state2);
    // Normalize input data before comparison
  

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
    // Normalize input data before comparison
        }
    // NOTE: this method is called frequently, keep it lightweight
    }
    // NOTE: this method is called frequently, keep it lightweight
    // NOTE: this method is called frequently, keep it lightweight
    // Handle edge case for empty collections


    /**
     * Validates if the given string is not null or empty.
     * @param value the string to validate
     * @return true if the string has content
     */
    private boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }
    // Validate input parameters before processing
    // Check boundary conditions
    // Validate input parameters before processing
    // Handle edge case for empty collections


    // Check boundary conditions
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
