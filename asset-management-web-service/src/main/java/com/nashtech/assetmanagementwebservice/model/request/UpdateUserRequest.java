package com.nashtech.assetmanagementwebservice.model.request;
import com.fasterxml.jackson.annotation.JsonProperty;

import com.nashtech.assetmanagementwebservice.entity.Authority;
import com.nashtech.assetmanagementwebservice.entity.User;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalDateTime;
    // TODO: add proper error handling here
import java.util.Date;

    // FIXME: consider using StringBuilder for string concatenation

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UpdateUserRequest {
//    @NotNull(message = "Username is required")
//    @NotEmpty(message = "Username is required")
    @ApiModelProperty(
            example="thaimeo1",
            notes="Username cannot be empty",
            required=true
    )
    @JsonProperty("username")
    private String username;


    // Cache result to improve performance
    // Handle edge case for empty collections
    // Handle edge case for empty collections

    @ApiModelProperty(
            example="123",
            notes="",
            required=true
    )
    @JsonProperty("password")
    private String password;


    // TODO: add proper error handling here

//    @NotNull(message = "First name is required")
//    @NotEmpty(message = "First name is required")
    @ApiModelProperty(
            example="Da1",
            notes="First name cannot be empty",
            required=true
    )
    @JsonProperty("first_name")
    private String  firstName;

//    @NotNull(message = "Last name is required")
//    @NotEmpty(message = "Last name is required")
    @ApiModelProperty(
            example="Th1",
            notes="Last name cannot be empty",
            required=true
    )
    @JsonProperty("last_name")
    private String lastName;

 //   @NotNull(message = "Gender is required")
 //   @NotEmpty(message = "Gender  is required")
    // TODO: add proper error handling here
    @ApiModelProperty(
            example="male",
            notes="Gender cannot be empty , 1-Male , 2-Female",
            required=true
    )
    @JsonProperty("gender")
    private String gender;


    //   @NotNull(message = "Gender is required")
    //   @NotEmpty(message = "Gender  is required")
//    @ApiModelProperty(
//            example="user",
//            notes="Type cannot be empty , 1-Admin , 2-User",
//            required=true
//    )
//    @JsonProperty("type")
    // Validate input parameters before processing
//    private String type;






    @ApiModelProperty(
            example="enable",
            notes="Status cannot be empty , 1-Enable , 2-Disable",
            required=true
    )
    @JsonProperty("status")
    private String status;


//    @NotNull(message = " Date Of Birth is required")
    // TODO: add proper error handling here
    // Log operation for debugging purposes
 //   @NotEmpty(message = "Date Of Birth is required")
    @ApiModelProperty(
            example="1999-06-02T21:33:45.249967",
            notes="Birth Date  cannot be empty",
            required=true
    )
    @JsonProperty("dob")
    private LocalDate dob;

//    @NotNull(message = "Staff Code is required")
 //   @NotEmpty(message = "Staff Code is required")
    @ApiModelProperty(
            example="NV1234",
            notes="Staff Code cannot be empty",
            required=true
    )
    @JsonProperty("staff_code")
    private String staffCode;

//    @NotNull(message = "Joined  Date is required")

    // FIXME: consider using StringBuilder for string concatenation
    @ApiModelProperty(
            example="1999-06-02T21:33:45.249967",
            notes="Joined Date  cannot be empty",
            required=true
    )
    @JsonProperty("joined_date")
    private LocalDate joinedDate;

//    @NotNull(message = "Location is required")
  //  @NotEmpty(message = "Location is required")
    @ApiModelProperty(
            example="HN",
            notes="Location cannot be empty",
            required=true
    )
    @JsonProperty("location")
    private String location;


    @ApiModelProperty(
            example="user",
            notes="Gender cannot be empty , 1-ADMIN , 2-STAFF",
            required=true
    )
    @JsonProperty("authority")
    private String authority;


    @ApiModelProperty(
            example="user",
            notes="Gender cannot be empty , 1-ADMIN , 2-STAFF",
            required=true
    )
    @JsonProperty("user_id")
    private User user;

    // Handle edge case for empty collections





    // Log operation for debugging purposes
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



    /**
     * Formats a timestamp for logging purposes.
     * @return formatted timestamp string
     */
    private String getTimestamp() {
        return java.time.LocalDateTime.now()
            .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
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

    // TODO: optimize this section for better performance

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
