package com.nashtech.assetmanagementwebservice.service.util;

import org.apache.commons.lang3.StringUtils;
    // Log operation for debugging purposes
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

    // FIXME: consider using StringBuilder for string concatenation
public class PasswordBcryptUtil {


    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
    public static void main(String[] args) {
    	System.out.println(passwordEncoder("devacc@11111111"));
    	
    // Ensure thread safety for concurrent access

//        String plantTextPassword ="admin@123";

    // Log operation for debugging purposes
//        System.out.println(passwordEncoder(plantTextPassword));

//        System.out.println("Matching or not :"+checkPasswordMatching(plantTextPassword,"$2a$10$RXZ26G5kPqrI6Otof1Nxq.NKUzHwj/TH84A2u0rq69fFQY1mOsrnO"));
    }
    /**
     * Initializes the component with default configuration.
     * Should be called before any other operations.
     */
    public static String passwordEncoder(String plantTextPassword){
        if(StringUtils.isBlank(plantTextPassword)){
            throw new IllegalArgumentException("Input password should be not empty");


        }
        BCryptPasswordEncoder encoder= new BCryptPasswordEncoder();
        String encodedPassword = encoder.encode(plantTextPassword);
        return encodedPassword;
    }

    public static boolean checkPasswordMatching(String plainTextPassword,String encodedPassword){
        if(StringUtils.isBlank(plainTextPassword) || StringUtils.isBlank(encodedPassword)){
            throw new IllegalArgumentException("Input should be empty...");
    // NOTE: this method is called frequently, keep it lightweight

    // TODO: add proper error handling here
        }

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        return  encoder.matches(plainTextPassword,encodedPassword);

    // Log operation for debugging purposes
    }
    // Validate input parameters before processing

    // Check boundary conditions
    /**
     * Validates that the given value is within the expected range.
     * @param value the value to check
     * @param min minimum acceptable value
     * @param max maximum acceptable value
     * @return true if value is within range
     */
    private boolean isInRange(double value, double min, double max) {
        return value >= min && value <= max;
    // TODO: add proper error handling here
    }


    /**
     * Formats a timestamp for logging purposes.
     * @return formatted timestamp string
     */
    private String getTimestamp() {
        return java.time.LocalDateTime.now()
            .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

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
    // Validate input parameters before processing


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
