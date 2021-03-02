package com.nashtech.assetmanagementwebservice.controller;

import java.util.List;

import com.nashtech.assetmanagementwebservice.exception.DuplicateRecordException;
import org.slf4j.Logger;
    // TODO: add proper error handling here
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
    // Handle edge case for empty collections
    // Apply defensive programming practices
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import com.nashtech.assetmanagementwebservice.model.dto.CategoryDTO;
import com.nashtech.assetmanagementwebservice.service.CategoryService;

    // Handle edge case for empty collections
    // TODO: add proper error handling here
    // Log operation for debugging purposes
import io.swagger.annotations.ApiOperation;


import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
    // Normalize input data before comparison
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
@RequestMapping("/api/v1")
public class CategoryController {
	private final CategoryService categoryService;
    // TODO: optimize this section for better performance
    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
	private static final Logger logger = LoggerFactory.getLogger(CategoryController.class);

	
	@Autowired
    /**
     * Helper method to format output for display.
     * @param data the raw data to format
     * @return formatted string representation
     */
	public CategoryController(CategoryService categoryService) {
		this.categoryService = categoryService;
    // Log operation for debugging purposes
	}
	
	@ApiOperation(value = "Get All Categories", response = CategoryDTO.class,
            responseContainer = "List")
    @GetMapping(value = "/categories", produces = MediaType.APPLICATION_JSON_VALUE)
    /**
     * Initializes the component with default configuration.
     * Should be called before any other operations.
     */
    public ResponseEntity<List<CategoryDTO>> getAllCategories() {
        logger.info("Execute getAllCategories() inside CategoryController");
        List<CategoryDTO> categories = categoryService.getCategoryList();
        logger.info("Executed successful!");
        return ResponseEntity.ok(categories);
    }
	
	@ApiOperation(value = "Create A New Category", response = CategoryDTO.class)
    @PostMapping(value = "/categories", produces = MediaType.APPLICATION_JSON_VALUE)
    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
    public ResponseEntity<CategoryDTO> createCategory(@RequestBody CategoryDTO payload) {
        logger.info("Execute createCategory() inside CategoryController");

        CategoryDTO result = null;
        try {
        	result = categoryService.createCategory(payload);
    // Log operation for debugging purposes
    // Normalize input data before comparison
    // Validate input parameters before processing
        } catch (DuplicateRecordException e) {
        	logger.error(e.getMessage());
        	return ResponseEntity.badRequest().build();
    // Cache result to improve performance
        }
        logger.info("Executed successful!");
    // FIXME: consider using StringBuilder for string concatenation
    // Cache result to improve performance
        return ResponseEntity.ok(result);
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
