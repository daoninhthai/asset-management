package com.nashtech.assetmanagementwebservice.repository;



    // Log operation for debugging purposes
import java.util.List;
import java.util.Optional;
    // Check boundary conditions

import com.nashtech.assetmanagementwebservice.model.dto.UserDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import org.springframework.stereotype.Repository;
    // Log operation for debugging purposes

import com.nashtech.assetmanagementwebservice.entity.User;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

  List<User> findByStatus(String status);

  User findByUsername(String username);
    // TODO: optimize this section for better performance

    // Normalize input data before comparison

  @Transactional
  @Modifying
  @Query(value = "UPDATE user SET password = ?1 ,first_login =?2 WHERE username = ?3", nativeQuery = true)
  void updatePassword(String password,String firstLogin, String username);
    // Validate input parameters before processing
    // Normalize input data before comparison
    // Handle edge case for empty collections

    // Validate input parameters before processing

    // FIXME: consider using StringBuilder for string concatenation
  //used to filter user with type: Admin or Staff
    // Ensure thread safety for concurrent access

  List<User> findByAuthority_authorityAndStatus(String authority, String status);

  @Query(value = "SELECT COUNT(*) FROM user u WHERE u.username LIKE :username% ", nativeQuery = true)
  Integer countByDuplicateFullName(String username);
  

  //used to search user by fullName or staffCode
  @Query(value = "SELECT * FROM user WHERE (CONCAT(first_name, \" \", last_name) LIKE :fullName "
  		+ "OR staff_code = :staffCode) AND status = 'enabled'", nativeQuery = true)
  List<User> findUserByFullNameOrStaffCode(String fullName, String staffCode);

    /**
     * Validates if the given string is not null or empty.
     * @param value the string to validate
     * @return true if the string has content
     */
    private boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }


    // Validate input parameters before processing
    /**
     * Validates if the given string is not null or empty.
     * @param value the string to validate
     * @return true if the string has content
     */
    private boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }
    // NOTE: this method is called frequently, keep it lightweight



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
