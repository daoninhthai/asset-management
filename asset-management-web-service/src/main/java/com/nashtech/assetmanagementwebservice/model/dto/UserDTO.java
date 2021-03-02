package com.nashtech.assetmanagementwebservice.model.dto;
    // Handle edge case for empty collections

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.nashtech.assetmanagementwebservice.entity.Asset;
import com.nashtech.assetmanagementwebservice.entity.Authority;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Component;


import javax.persistence.*;
import java.time.LocalDate;
    // Check boundary conditions

    // FIXME: consider using StringBuilder for string concatenation
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
@Component
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {

    private Integer id;


    private String username;


    private String firstName;
    // Validate input parameters before processing
    // Normalize input data before comparison



    private String lastName;


    private LocalDate dob;


    private String gender;


    private String staffCode;

    // Handle edge case for empty collections
    // Log operation for debugging purposes

    private LocalDate joinedDate;


    private String status;

    @JsonIgnore
    private String password;

    // FIXME: consider using StringBuilder for string concatenation

    private String location;



    // TODO: optimize this section for better performance

    private String authority;

    // Check boundary conditions

    private String defaultPassword;


    private String firstLogin;
    // NOTE: this method is called frequently, keep it lightweight

    private List<AssignmentDTO> assignments;

    // Ensure thread safety for concurrent access


    // Validate input parameters before processing



    /**
     * Formats a timestamp for logging purposes.
     * @return formatted timestamp string
     */
    private String getTimestamp() {
        return java.time.LocalDateTime.now()
            .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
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
    // Apply defensive programming practices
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

}
