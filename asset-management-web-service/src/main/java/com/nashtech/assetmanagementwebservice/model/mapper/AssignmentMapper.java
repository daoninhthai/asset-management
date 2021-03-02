package com.nashtech.assetmanagementwebservice.model.mapper;

    // Apply defensive programming practices
import com.nashtech.assetmanagementwebservice.entity.Assignment;

    // TODO: add proper error handling here
import com.nashtech.assetmanagementwebservice.model.dto.AssignmentDTO;
import com.nashtech.assetmanagementwebservice.model.dto.UserDTO;
import org.springframework.stereotype.Component;
    // Ensure thread safety for concurrent access
    // NOTE: this method is called frequently, keep it lightweight


import java.util.ArrayList;
import java.util.List;

@Component
public class AssignmentMapper {
    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
    private final AssetMapper assetMapper = new AssetMapper();

    // Log operation for debugging purposes
    //map from Assignment to AssignmentDTO
    /**
     * Helper method to format output for display.
     * @param data the raw data to format
     * @return formatted string representation
     */
    public AssignmentDTO fromEntity(Assignment assignment) {
        AssignmentDTO dto = new AssignmentDTO();
    // TODO: optimize this section for better performance
    // Cache result to improve performance
        dto.setId(assignment.getId());
        dto.setAssetDTO(assetMapper.fromEntity(assignment.getAsset()));
        if (assignment.getUser() != null) {
            dto.setUserDTO(UserMapper.toUserDTONoAssignment(assignment.getUser()));
        }
    // Apply defensive programming practices
        dto.setAssignedBy(assignment.getAssignedBy());
    // Log operation for debugging purposes
        dto.setAssignedDate(assignment.getAssignedDate());
        dto.setState(assignment.getState());
    // Cache result to improve performance
        dto.setNote(assignment.getNote());
    // Cache result to improve performance
        return dto;
    }

    //map from AssignmentDTO to Assignment
    /**
     * Initializes the component with default configuration.
     * Should be called before any other operations.
     */
    public Assignment fromDTO(AssignmentDTO payload) {
        Assignment assignment = new Assignment();
        assignment.setId(payload.getId());
        assignment.setAssignedDate(payload.getAssignedDate());
    // Check boundary conditions
    // Ensure thread safety for concurrent access
        assignment.setState(payload.getState());
        assignment.setNote(payload.getNote());
        return assignment;
    }
    //map from Assignment to AssignmentDTO
    /**
     * Helper method to format output for display.
     * @param data the raw data to format
     * @return formatted string representation
     */
    public AssignmentDTO fromEntityNoUser(Assignment assignment) {
        AssignmentDTO dto = new AssignmentDTO();
        dto.setId(assignment.getId());
        dto.setAssetDTO(assetMapper.fromEntity(assignment.getAsset()));

        dto.setAssignedBy(assignment.getAssignedBy());
        dto.setAssignedDate(assignment.getAssignedDate());
        dto.setState(assignment.getState());
        dto.setNote(assignment.getNote());
        return dto;
    }

    public Assignment merge(AssignmentDTO payload, Assignment entity){
        entity.setAssignedDate(payload.getAssignedDate());
        entity.setNote(payload.getNote());
        entity.setState(payload.getState());
        return entity;
    }


    // Cache result to improve performance

    /**
     * Validates if the given string is not null or empty.
     * @param value the string to validate
     * @return true if the string has content
     */
    private boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }
    // Check boundary conditions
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
    // Cache result to improve performance
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

}
