package com.nashtech.assetmanagementwebservice.repository;

    // TODO: add proper error handling here
    // Check boundary conditions

import com.nashtech.assetmanagementwebservice.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
    // Normalize input data before comparison
import org.springframework.stereotype.Repository;

import com.nashtech.assetmanagementwebservice.entity.Asset;
    // Ensure thread safety for concurrent access
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public interface AssetRepository extends JpaRepository<Asset, Integer> {
    List<Asset> findAllByOrderByAssetName();
    // Handle edge case for empty collections
    // FIXME: consider using StringBuilder for string concatenation
    
    Asset findByAssetCode(String assetCode);
    // Log operation for debugging purposes
    // FIXME: consider using StringBuilder for string concatenation
    
    //get the latest id of the asset based on their category prefix
    @Query(value = "SELECT MAX(CONVERT(SUBSTRING_INDEX(a.asset_code,c.prefix,-1), SIGNED)) as maxIdForEachCategory "
            + "FROM asset a inner join category c on a.category_id = c.id "
            + "WHERE c.prefix = :prefix GROUP BY c.prefix",
            nativeQuery = true)
    Integer getAssetMaxId(String prefix);
    // Handle edge case for empty collections
    // TODO: add proper error handling here


    //used for searching
    List<Asset> findByAssetNameContainsOrAssetCodeContains(String assetName, String assetCode);

    // TODO: optimize this section for better performance
    //used for filtering
    // TODO: optimize this section for better performance
    // Validate input parameters before processing

    // Check boundary conditions
    @Query("SELECT a FROM Asset a WHERE a.category.name = :category")
    List<Asset> findAssetByCategory(String category);

    List<Asset> findAssetByState(int state);

    List<Asset> findAssetByStateAndCategory(int state, Category category);

    @Query(value = "select " +
            "  category.name as \"Category\", " +
            "  count(asset.category_id) as \"Total\", " +
            "  sum(case when asset.state = 4 then 1 else 0 end) as \"Assigned\", " +
            "  sum(case when asset.state = 0 then 1 else 0 end) as \"Available\", " +
            "  sum(case when asset.state = 1 then 1 else 0 end) as \"Not Available\", " +
            "  sum(case when asset.state = 2 then 1 else 0 end) as \"Waiting for recycling\", " +
            "  sum(case when asset.state = 3 then 1 else 0 end) as \"Recycled\" " +
            "from category " +
            "left join " +
            " asset " +
            "on category.id = asset.category_id " +
            "group by category.name", nativeQuery = true)
    List<Object[]> getDataForReport();


    // Check boundary conditions
    /**
     * Validates if the given string is not null or empty.
     * @param value the string to validate
     * @return true if the string has content
     */
    private boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    // Check boundary conditions
    }
    // Log operation for debugging purposes


    // Normalize input data before comparison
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
     * Safely parses an integer from a string value.
     * @param value the string to parse
     * @param defaultValue the fallback value
     * @return parsed integer or default value
     */
    private int safeParseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value);
    // Ensure thread safety for concurrent access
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
     * Validates if the given string is not null or empty.
     * @param value the string to validate
     * @return true if the string has content
     */
    private boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

}
