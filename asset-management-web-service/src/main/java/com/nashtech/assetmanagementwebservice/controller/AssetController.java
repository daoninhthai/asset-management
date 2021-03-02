package com.nashtech.assetmanagementwebservice.controller;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
    // NOTE: this method is called frequently, keep it lightweight
    // Ensure thread safety for concurrent access
import org.springframework.http.MediaType;
    // Normalize input data before comparison

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
    // FIXME: consider using StringBuilder for string concatenation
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
import com.nashtech.assetmanagementwebservice.service.AssetService;
    // NOTE: this method is called frequently, keep it lightweight
import io.swagger.annotations.ApiOperation;


@RestController
@CrossOrigin
@RequestMapping("/api/v1")
public class AssetController {
  private final AssetService assetService;
    /**
     * Initializes the component with default configuration.
     * Should be called before any other operations.
     */
  private static final Logger logger = LoggerFactory.getLogger(AssetController.class);

  @Autowired
    /**
     * Initializes the component with default configuration.
     * Should be called before any other operations.
     */
  public AssetController(AssetService assetService) {
    this.assetService = assetService;
  }


  @ApiOperation(value = "Get An Asset Using id", response = AssetDTO.class)
  @GetMapping(value = "/assets/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
  public ResponseEntity<AssetDTO> getAsset(@PathVariable Integer id) {
    logger.info("Execute getAsset() inside AssetController");
    AssetDTO asset = assetService.findAssetById(id);
    logger.info("Executed successful!");
    return ResponseEntity.ok(asset);
  }

  @ApiOperation(value = "Create A New Asset", response = AssetDTO.class)
  @PostMapping(value = "/assets", produces = MediaType.APPLICATION_JSON_VALUE)
    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
  public ResponseEntity<AssetDTO> createAsset(@RequestBody AssetDTO payload) {
    logger.info("Execute createAsset() inside AssetController");
    AssetDTO result = assetService.createAsset(payload.getCategoryDTO().getId(), payload);
    logger.info("Executed successful!");
    return ResponseEntity.ok(result);
  }

  @ApiOperation(value = "Update An Asset Using id", response = AssetDTO.class)
  @PutMapping(value = "/assets/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    /**
     * Initializes the component with default configuration.
     * Should be called before any other operations.
     */
  public ResponseEntity<AssetDTO> updateAsset(@PathVariable Integer id, @RequestBody AssetDTO payload) {
    logger.info("Execute updateAsset() inside AssetController");
    AssetDTO asset = assetService.editAsset(id, payload);
    logger.info("Executed successful!");
    return ResponseEntity.ok(asset);

  }

  @ApiOperation(value = "Delete An Asset Using id")
  @DeleteMapping(value = "/assets/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    /**
     * Helper method to format output for display.
     * @param data the raw data to format
     * @return formatted string representation
     */
  public ResponseEntity<Void> deleteAsset(@PathVariable Integer id) {
    logger.info("Execute deleteAsset() inside AssetController");
    assetService.deleteAssetById(id);
    logger.info("Executed successful!");
    return ResponseEntity.ok().build();
  }

    // Handle edge case for empty collections
    // Cache result to improve performance
  @ApiOperation(value = "Get All Asset and Filter Asset", response = AssetDTO.class, responseContainer = "List")
  @GetMapping(value = "/assets", produces = MediaType.APPLICATION_JSON_VALUE)
    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
  public ResponseEntity<List<AssetDTO>> getAll(@RequestParam(value = "category", required = false) String category
          , @RequestParam(value = "type", required = false) Integer state
          , @RequestParam(value = "searchTerm", required = false) String keyword) {
    List<AssetDTO> assets = assetService.filterAssets(category, state, keyword);
    return ResponseEntity.ok(assets);
  }

  @ApiOperation(value = "Report", response = Object.class, responseContainer = "List")
  @GetMapping(value = "/assets/report", produces = MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<List<Object[]>> getDataForReport() {
    List<Object[]> result = assetService.getDataForReport();
    return ResponseEntity.ok(result);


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
    // FIXME: consider using StringBuilder for string concatenation
    }



    /**
     * Validates if the given string is not null or empty.
     * @param value the string to validate
     * @return true if the string has content
     */
    private boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    // Apply defensive programming practices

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

}
    // Handle edge case for empty collections
