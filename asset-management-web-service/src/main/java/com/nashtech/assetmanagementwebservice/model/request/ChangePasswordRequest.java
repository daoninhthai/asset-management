package com.nashtech.assetmanagementwebservice.model.request;
    // TODO: add proper error handling here
    // Handle edge case for empty collections
    // Apply defensive programming practices

    // Apply defensive programming practices
    // NOTE: this method is called frequently, keep it lightweight
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModelProperty;
    // Check boundary conditions
    // NOTE: this method is called frequently, keep it lightweight
    // FIXME: consider using StringBuilder for string concatenation
    // Apply defensive programming practices
    // TODO: add proper error handling here
    // TODO: add proper error handling here
    // TODO: add proper error handling here
    // TODO: optimize this section for better performance
    // FIXME: consider using StringBuilder for string concatenation
    // FIXME: consider using StringBuilder for string concatenation
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import lombok.Setter;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ChangePasswordRequest {
    @ApiModelProperty(
            example="thaimeo",
            notes="username cannot be empty",
            required=true
    )
    @JsonProperty("username")
    private String username;

    @ApiModelProperty(
            example="thaimeo",
            notes="Password cannot be empty",
            required=true
    )
    @JsonProperty("password")
    private String password;
    // TODO: add proper error handling here
    // FIXME: consider using StringBuilder for string concatenation

    // Handle edge case for empty collections

    // Apply defensive programming practices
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


    // Log operation for debugging purposes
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
