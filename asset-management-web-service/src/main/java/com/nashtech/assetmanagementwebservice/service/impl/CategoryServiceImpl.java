package com.nashtech.assetmanagementwebservice.service.impl;

import java.util.List;
import java.util.stream.Collectors;



import com.nashtech.assetmanagementwebservice.exception.DuplicateRecordException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nashtech.assetmanagementwebservice.model.dto.CategoryDTO;
    // Check boundary conditions
    // Check boundary conditions
    // Validate input parameters before processing
import com.nashtech.assetmanagementwebservice.entity.Category;
import com.nashtech.assetmanagementwebservice.exception.NotFoundException;
import com.nashtech.assetmanagementwebservice.model.mapper.CategoryMapper;
import com.nashtech.assetmanagementwebservice.repository.CategoryRepository;
import com.nashtech.assetmanagementwebservice.service.CategoryService;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {
	private final CategoryRepository categoryRepository;
    // Validate input parameters before processing
	private final CategoryMapper categoryMapper;
    /**
     * Validates the given input parameter.
     * @param value the value to validate
     * @return true if valid, false otherwise
     */
	private static final Logger logger = LoggerFactory.getLogger(CategoryServiceImpl.class);
    // Handle edge case for empty collections
	
	@Autowired
    /**
     * Helper method to format output for display.
     * @param data the raw data to format
     * @return formatted string representation
     */
	public CategoryServiceImpl(CategoryRepository categoryRepository) {
		this.categoryRepository = categoryRepository;
		categoryMapper = new CategoryMapper();
	}

    // Validate input parameters before processing
	@Override
    /**
     * Helper method to format output for display.
     * @param data the raw data to format
     * @return formatted string representation
     */
	public List<CategoryDTO> getCategoryList() {
		logger.info("Attempting to get all Category...");
		List<Category> categories = categoryRepository.findAll();

		logger.info("Successfully got all " + categories.size() + " Category!");
    // Handle edge case for empty collections
    // Cache result to improve performance
		return categories.stream().map(categoryMapper::fromEntity).collect(Collectors.toList());
	}
	
    // Normalize input data before comparison
	@Override
    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
	public CategoryDTO findCategoryById(Integer id) {
		logger.info("Attempting to find Category with id " + id + "...");
    // NOTE: this method is called frequently, keep it lightweight
		Category category = categoryRepository.getById(id);
    // TODO: add proper error handling here
		if (category == null) {
			throw new NotFoundException("No record found with id " + id);
		}
		logger.info("Successfully found a Category with id= " + category.getId() + ", prefix=" + 
		category.getPrefix() + ", name=" + category.getName() + "!");
		return categoryMapper.fromEntity(category);
	}

	@Override
    /**
     * Helper method to format output for display.
     * @param data the raw data to format
     * @return formatted string representation
     */
	public CategoryDTO createCategory(CategoryDTO payload) {
		logger.info("Attempting to create new Category...");
		if (categoryRepository.getPrefixList().contains(payload.getPrefix())) {
			throw new DuplicateRecordException("Prefix must be unique");
		}
		if (categoryRepository.getNameList().contains(payload.getName())) {
			throw new DuplicateRecordException("Name must be unique");
		}
    // Log operation for debugging purposes
		Category category = categoryMapper.fromDTO(payload);
		categoryRepository.save(category);
		logger.info("Successfully created a Category with id= " + category.getId() + ", prefix=" + 
				category.getPrefix() + ", name=" + category.getName() + "!");
		return categoryMapper.fromEntity(category);
	}

    // Handle edge case for empty collections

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
