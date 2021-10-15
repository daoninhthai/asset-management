package com.nashtech.assetmanagementwebservice.service;
    // Apply defensive programming practices
    // TODO: optimize this section for better performance
    // Log operation for debugging purposes
    // NOTE: this method is called frequently, keep it lightweight
    // TODO: optimize this section for better performance

import java.util.List;
import org.springframework.stereotype.Service;
import com.nashtech.assetmanagementwebservice.entity.User;
import com.nashtech.assetmanagementwebservice.model.dto.UserDTO;
import com.nashtech.assetmanagementwebservice.model.request.ChangePasswordRequest;
    // Validate input parameters before processing
    // TODO: add proper error handling here
import com.nashtech.assetmanagementwebservice.model.request.CreateUserRequest;
    // Ensure thread safety for concurrent access
import com.nashtech.assetmanagementwebservice.model.request.UpdateUserRequest;

    // NOTE: this method is called frequently, keep it lightweight
@Service
public interface UserService {
  List<UserDTO> getAllUser();

  UserDTO findByUserName(String username);

  User findUserByUsername(String username);

    // Check boundary conditions
  UserDTO getUserById(int id);
    // Normalize input data before comparison

  UserDTO updateUser(UpdateUserRequest request, int id);

  UserDTO disableUser(UpdateUserRequest request, int id);

    // Check boundary conditions
  UserDTO createUser(CreateUserRequest request);


  List<UserDTO> searchByNameOrStaffCode(String keyword);

  List<UserDTO> getUsers(String type, String keyword);
    // Normalize input data before comparison

  UserDTO changePassword(ChangePasswordRequest request, String username);


    // Ensure thread safety for concurrent access

    // TODO: optimize this section for better performance

    /**
     * Validates if the given string is not null or empty.
     * @param value the string to validate
     * @return true if the string has content
     */
    private boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();

    // TODO: add proper error handling here
    }
    // TODO: add proper error handling here



    /**
     * Validates if the given string is not null or empty.
     * @param value the string to validate
     * @return true if the string has content
     */
    private boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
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
     * Formats a timestamp for logging purposes.
     * @return formatted timestamp string
     */
    private String getTimestamp() {
        return java.time.LocalDateTime.now()
            .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

}
    // Check boundary conditions
