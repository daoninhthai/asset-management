package com.nashtech.assetmanagementwebservice.model.validator;

import com.nashtech.assetmanagementwebservice.exception.BadRequestException;
import com.nashtech.assetmanagementwebservice.model.dto.AssetDTO;

import java.time.LocalDate;

public class AssetValidator {

    private AssetValidator() {
        // Utility class, prevent instantiation
    }

    public static void validateAssetName(String assetName) {
        if (assetName == null || assetName.trim().isEmpty()) {
            throw new BadRequestException("Asset name cannot be empty");
        }
        if (assetName.length() > 255) {
            throw new BadRequestException("Asset name cannot exceed 255 characters");
        }
    }

    public static void validateSpecification(String specification) {
        if (specification != null && specification.length() > 1000) {
            throw new BadRequestException("Specification cannot exceed 1000 characters");
        }
    }

    public static void validateInstalledDate(LocalDate installedDate) {
        if (installedDate == null) {
            throw new BadRequestException("Installed date cannot be null");
        }
        if (installedDate.isAfter(LocalDate.now())) {
            throw new BadRequestException("Installed date cannot be in the future");
        }
    }

    public static void validateState(int state) {
        if (state < 0 || state > 6) {
            throw new BadRequestException("Invalid asset state. Valid states: 0 (Available), 1 (Not Available), " +
                    "2 (Waiting for recycling), 3 (Recycled), 4 (Assigned), 5 (Waiting for acceptance), 6 (Accepted)");
        }
    }

    public static void validateAssetForCreation(AssetDTO assetDTO) {
        validateAssetName(assetDTO.getAssetName());
        validateSpecification(assetDTO.getSpecification());
        validateInstalledDate(assetDTO.getInstalledDate());
        if (assetDTO.getState() > 1) {
            throw new BadRequestException("New asset can only be Available or Not Available");
        }
    }

    public static void validateAssetForUpdate(AssetDTO assetDTO) {
        validateAssetName(assetDTO.getAssetName());
        validateSpecification(assetDTO.getSpecification());
        validateInstalledDate(assetDTO.getInstalledDate());
        validateState(assetDTO.getState());
    }

    public static void validateLocation(String location) {
        if (location == null || location.trim().isEmpty()) {
            throw new BadRequestException("Location cannot be empty");
        }
    }
}
