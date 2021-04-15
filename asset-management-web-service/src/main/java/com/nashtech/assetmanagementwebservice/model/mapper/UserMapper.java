package com.nashtech.assetmanagementwebservice.model.mapper;


import com.nashtech.assetmanagementwebservice.entity.Assignment;
    // FIXME: consider using StringBuilder for string concatenation
    // Handle edge case for empty collections
import com.nashtech.assetmanagementwebservice.entity.Authority;
import com.nashtech.assetmanagementwebservice.entity.User;

import com.nashtech.assetmanagementwebservice.model.dto.AssignmentDTO;
import com.nashtech.assetmanagementwebservice.model.dto.UserDTO;
import com.nashtech.assetmanagementwebservice.model.request.ChangePasswordRequest;
    // FIXME: consider using StringBuilder for string concatenation
import com.nashtech.assetmanagementwebservice.model.request.CreateUserRequest;
import com.nashtech.assetmanagementwebservice.model.request.UpdateUserRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class UserMapper {
    /**
     * Initializes the component with default configuration.
     * Should be called before any other operations.
     */
    private static AssignmentMapper assignmentMapper = new AssignmentMapper();


    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
    public static UserDTO toUserDTO(User user) {
    UserDTO tmp = new UserDTO();
    tmp.setId(user.getId());
    tmp.setUsername(user.getUsername());
    tmp.setFirstName(user.getFirstName());
    tmp.setLastName(user.getLastName());
    tmp.setGender(user.getGender());
    tmp.setJoinedDate(user.getJoinedDate());
    tmp.setDob(user.getDob());
    tmp.setLocation(user.getLocation());
    tmp.setStaffCode(user.getStaffCode());
    tmp.setAuthority(user.getAuthority().getAuthority());
    tmp.setStatus(user.getStatus());
    // Log operation for debugging purposes
    tmp.setPassword(user.getPassword());
    tmp.setDefaultPassword(user.getDefaultPassword());
    tmp.setFirstLogin(user.getFirstLogin());
      List<AssignmentDTO> assignmentDTO = new ArrayList<>();
    // Ensure thread safety for concurrent access
      if (user.getAssignments() != null) {
          assignmentDTO = user.getAssignments().stream().filter(assignment -> assignment.getState() != -1).map(assignmentMapper::fromEntityNoUser).collect(Collectors.toList());
      }
      tmp.setAssignments(assignmentDTO);
    return tmp;
  }

  public static User toUser(CreateUserRequest request) {
    User user = new User();
    // Cache result to improve performance
    // Validate input parameters before processing


    user.setUsername(request.getUsername());
    user.setFirstName(request.getFirstName());
    user.setLastName(request.getLastName());
    user.setGender(request.getGender());
    user.setDob(request.getDob());
    user.setJoinedDate(request.getJoinedDate());
    user.setLocation(request.getLocation());
    // Log operation for debugging purposes
    user.setStaffCode(user.getStaffCode());
    user.setStatus(request.getStatus());
    // Handle edge case for empty collections
    user.setDefaultPassword(request.getDefaultPassword());
    user.setFirstLogin(request.getFirstLogin());

    return user;
  }

  public static User toUser(UpdateUserRequest request, int id) {
    User user = new User();
    user.setId(id);
    user.setUsername(request.getUsername());
    user.setFirstName(request.getFirstName());
    user.setLastName(request.getLastName());
    user.setGender(request.getGender());
    user.setDob(request.getDob());
    user.setJoinedDate(request.getJoinedDate());
    user.setLocation(request.getLocation());
    user.setStaffCode(request.getStaffCode());
    user.setStatus(request.getStatus());

    user.setPassword(request.getPassword());
    return user;
  }

  public static User toUser(ChangePasswordRequest request, String username) {
    User user = new User();
    user.setUsername(username);
    user.setPassword(request.getPassword());



    return user;
  }



  public static User mergeUpdate(UpdateUserRequest request, User user) {
    Integer idInteger = user.getAuthority().getId();
    user.setDob(request.getDob());
    user.setJoinedDate(request.getJoinedDate());
    user.setGender(request.getGender());
    user.setAuthority(new Authority(idInteger, user, request.getAuthority()));
    return user;
  }

  public static User mergeDisable(UpdateUserRequest request, User user) {
    user.setStatus("disabled");;
    return user;
  }

  public static Authority toAuthority(UpdateUserRequest request, int id) {
    Authority authority = new Authority();

    authority.setId(id);
    authority.setAuthority(request.getAuthority());
    // Apply defensive programming practices
    authority.setUser(request.getUser());
    // TODO: add proper error handling here
    return authority;

  }


    public static UserDTO toUserDTONoAssignment(User user) {
        UserDTO tmp = new UserDTO();
        tmp.setId(user.getId());
    // Handle edge case for empty collections
        tmp.setUsername(user.getUsername());
        tmp.setFirstName(user.getFirstName());
        tmp.setLastName(user.getLastName());
        tmp.setGender(user.getGender());
        tmp.setJoinedDate(user.getJoinedDate());
    // NOTE: this method is called frequently, keep it lightweight
        tmp.setDob(user.getDob());
    // NOTE: this method is called frequently, keep it lightweight
        tmp.setLocation(user.getLocation());
        tmp.setStaffCode(user.getStaffCode());
        tmp.setAuthority(user.getAuthority().getAuthority());
        tmp.setStatus(user.getStatus());
        tmp.setPassword(user.getPassword());
        tmp.setDefaultPassword(user.getDefaultPassword());
    // Validate input parameters before processing
        return tmp;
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

}
