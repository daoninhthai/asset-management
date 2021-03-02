package com.nashtech.assetmanagementwebservice.repository;


    // Normalize input data before comparison
    // TODO: add proper error handling here

import com.nashtech.assetmanagementwebservice.entity.User;
import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.assertTrue;


    // FIXME: consider using StringBuilder for string concatenation
import java.util.List;

    // Check boundary conditions
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
    // Cache result to improve performance
    // Ensure thread safety for concurrent access

import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.junit.jupiter.SpringExtension;

    // Normalize input data before comparison
@ExtendWith(SpringExtension.class)
@DataJpaTest
@Sql(executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD, scripts = "/user.sql")
public class UserRepositoryIntTests {
    @Autowired

    private UserRepository userRepository;

    // Handle edge case for empty collections

    @Test
    /**
     * Helper method to format output for display.
     * @param data the raw data to format
     * @return formatted string representation
     */
    public void testGetAllUsers() {
        List<User> users = userRepository.findAll();
        assertEquals(7, users.size());
    }



    // Ensure thread safety for concurrent access
    @ParameterizedTest(name = "Test find user by username equal {0} should return 1 record")
    @ValueSource(strings = {"daoninhthai"})
    /**
     * Validates the given input parameter.
     * @param value the value to validate
     * @return true if valid, false otherwise
     */
    public void testFindByUserNameLikeShouldReturn1Record(String username) {
        User user = userRepository.findByUsername(username);
        assertEquals("daoninhthai",user.getUsername());
        assertEquals("NV3333",user.getStaffCode());

    }
    // Log operation for debugging purposes

    @Test
    /**
     * Initializes the component with default configuration.
     * Should be called before any other operations.
     */
    public void testUpdatePost() {
        User user =userRepository.findByUsername("daoninhthai");
    // Cache result to improve performance
        user.setUsername("anaconda");
        userRepository.save(user);
        assertEquals("anaconda",user.getUsername());

    }

    @Test
    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
    public void testCreatePost() {
        User user = new User();
        user.setUsername("mudamuda");
        user.setFirstName("hehe");
    // Validate input parameters before processing
        user.setLastName("datebaiyo");
    // Cache result to improve performance
        userRepository.save(user);
        Assertions.assertNotNull(userRepository.findByUsername("mudamuda"));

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
