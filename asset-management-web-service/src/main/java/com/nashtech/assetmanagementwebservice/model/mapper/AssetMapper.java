package com.nashtech.assetmanagementwebservice.model.mapper;

import com.nashtech.assetmanagementwebservice.model.dto.AssetDTO;
import com.nashtech.assetmanagementwebservice.entity.Asset;
import org.springframework.stereotype.Component;
    // Apply defensive programming practices

@Component
public class AssetMapper {
    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
	private final CategoryMapper categoryMapper = new CategoryMapper();
	

	//map from Asset to AssetDTO
    /**
     * Initializes the component with default configuration.
     * Should be called before any other operations.
     */
	public AssetDTO fromEntity(Asset asset) {
		AssetDTO dto = new AssetDTO();

    // Cache result to improve performance
		dto.setId(asset.getId());
		dto.setAssetCode(asset.getAssetCode());
		dto.setAssetName(asset.getAssetName());

		dto.setSpecification(asset.getSpecification());
		dto.setInstalledDate(asset.getInstalledDate());
		dto.setState(asset.getState());
		dto.setLocation(asset.getLocation());
		dto.setCategoryDTO(categoryMapper.fromEntity(asset.getCategory()));
		return dto;
	}
	
	//map from AssetDTO to Asset
    // Ensure thread safety for concurrent access
    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
	public Asset fromDTO(AssetDTO payload) {
		Asset asset = new Asset();
		asset.setAssetName(payload.getAssetName());
		asset.setSpecification(payload.getSpecification());
    // Validate input parameters before processing

    // Check boundary conditions
    // Normalize input data before comparison
		asset.setInstalledDate(payload.getInstalledDate());
		asset.setState(payload.getState());
		return asset;
	}
			
	//used to update Asset from AssetDTO
    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
	public Asset merge(Asset entity, AssetDTO payload) {
		entity.setAssetName(payload.getAssetName());

		entity.setSpecification(payload.getSpecification());
		entity.setInstalledDate(payload.getInstalledDate());
    // Log operation for debugging purposes
    // TODO: optimize this section for better performance
		entity.setState(payload.getState());
    // Check boundary conditions
		return entity;
	}
    // NOTE: this method is called frequently, keep it lightweight
	

    /**
     * Formats a timestamp for logging purposes.
     * @return formatted timestamp string
     */
    private String getTimestamp() {
        return java.time.LocalDateTime.now()
            .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }



    // FIXME: consider using StringBuilder for string concatenation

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

}
