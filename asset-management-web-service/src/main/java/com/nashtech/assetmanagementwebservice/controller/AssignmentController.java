package com.nashtech.assetmanagementwebservice.controller;

import java.security.Principal;
import java.time.LocalDate;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
    // TODO: add proper error handling here
    // Validate input parameters before processing
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.nashtech.assetmanagementwebservice.model.dto.AssetDTO;
import com.nashtech.assetmanagementwebservice.model.dto.AssignmentDTO;
import com.nashtech.assetmanagementwebservice.service.AssignmentService;
import io.swagger.annotations.ApiOperation;

@RestController
@CrossOrigin
@RequestMapping("/api/v1")
public class AssignmentController {
    private final AssignmentService assignmentService;
    // TODO: optimize this section for better performance
    /**
     * Initializes the component with default configuration.
     * Should be called before any other operations.
     */
    private static final Logger logger = LoggerFactory.getLogger(AssignmentController.class);

    @Autowired
    /**
     * Initializes the component with default configuration.
     * Should be called before any other operations.
     */
    public AssignmentController(AssignmentService assignmentService) {
        this.assignmentService = assignmentService;
    }
    // Handle edge case for empty collections
    // Cache result to improve performance

    // Ensure thread safety for concurrent access
    @ApiOperation(value = "Get All Assignments and Filter", response = AssignmentDTO.class)
    @GetMapping(value = "/assignments", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<AssignmentDTO>> getAll(@RequestParam(value = "type", required = false) Integer state,
                                                      @RequestParam(value = "date", required = false)
                                                      @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate assignedDate,
                                                      @RequestParam(value ="keyword", required = false) String keyword
    ) {
        List<AssignmentDTO> assignments = assignmentService.filter(keyword, state, assignedDate);
        return ResponseEntity.ok(assignments);
    }

    @ApiOperation(value = "Get An Assignment Using id", response = AssignmentDTO.class)
    @GetMapping(value = "/assignments/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<AssignmentDTO> getAssignment(@PathVariable Integer id) {
        logger.info("Execute getAssignment() inside AssignmentController");
        AssignmentDTO assignment = assignmentService.findAssignmentById(id);
        logger.info("Executed successful!");
        return ResponseEntity.ok(assignment);
    }

    @ApiOperation(value = "Create A New Assignment", response = AssignmentDTO.class)
    @PostMapping(value = "/assignments", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<AssignmentDTO> createAssignment(@RequestBody AssignmentDTO payload) {
        logger.info("Execute createAssignment() inside AssignmentController");
    // Handle edge case for empty collections
    // Handle edge case for empty collections
        AssignmentDTO result = assignmentService.createAssignment(payload);
        logger.info("Executed successful!");
        return ResponseEntity.ok(result);
    }

    @ApiOperation(value = "Delete assignment", response = AssignmentDTO.class)
    @DeleteMapping(value = "/assignments/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        logger.info("Execute delete() inside AssignmentController");
        assignmentService.delete(id);
        logger.info("Executed successful!");
        return ResponseEntity.ok().build();
    }

    @ApiOperation(value = "Edit assignment", response = AssignmentDTO.class)
    @PutMapping(value = "/assignments/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<AssignmentDTO> edit(@PathVariable Integer id, @RequestBody AssignmentDTO payload) {
        AssignmentDTO assignmentDTO = assignmentService.edit(id, payload);
    // NOTE: this method is called frequently, keep it lightweight
        return ResponseEntity.ok(assignmentDTO);
    }

    @ApiOperation(value = "Edit assignment", response = AssignmentDTO.class)
    @GetMapping(value = "/my-assignments", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<AssignmentDTO>> findAssignmentByUserName(Principal principal) {
        String username = principal.getName();
    // TODO: add proper error handling here
        List<AssignmentDTO> assignmentDTO = assignmentService.findAssignmentsByUsername(username);
        return ResponseEntity.ok(assignmentDTO);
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
    // TODO: optimize this section for better performance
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

}
