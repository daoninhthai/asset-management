package com.nashtech.assetmanagementwebservice.service.impl;

import com.nashtech.assetmanagementwebservice.entity.Asset;
import com.nashtech.assetmanagementwebservice.repository.AssetRepository;
import com.nashtech.assetmanagementwebservice.service.ExportService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;
import java.util.List;

@Service
@Transactional
public class ExportServiceImpl implements ExportService {

    private final AssetRepository assetRepository;
    private static final Logger logger = LoggerFactory.getLogger(ExportServiceImpl.class);

    @Autowired
    public ExportServiceImpl(AssetRepository assetRepository) {
        this.assetRepository = assetRepository;
    }

    @Override
    public ByteArrayOutputStream exportAssetReport() {
        logger.info("Attempting to export asset report...");
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintWriter writer = new PrintWriter(outputStream);

        // CSV Header
        writer.println("Asset Code,Asset Name,Category,Specification,Installed Date,State,Location");

        List<Asset> assets = assetRepository.findAllByOrderByAssetName();
        for (Asset asset : assets) {
            String categoryName = asset.getCategory() != null ? asset.getCategory().getName() : "";
            String stateName = getStateName(asset.getState());
            writer.println(
                    escapeCsv(asset.getAssetCode()) + "," +
                    escapeCsv(asset.getAssetName()) + "," +
                    escapeCsv(categoryName) + "," +
                    escapeCsv(asset.getSpecification()) + "," +
                    asset.getInstalledDate() + "," +
                    escapeCsv(stateName) + "," +
                    escapeCsv(asset.getLocation())
            );
        }

        writer.flush();
        writer.close();
        logger.info("Successfully exported asset report with " + assets.size() + " records!");
        return outputStream;
    }

    @Override
    public ByteArrayOutputStream exportUserReport() {
        logger.info("Attempting to export user report...");
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintWriter writer = new PrintWriter(outputStream);

        // CSV Header
        writer.println("Staff Code,Username,First Name,Last Name,Gender,DOB,Joined Date,Location,Status");

        writer.flush();
        writer.close();
        logger.info("Successfully exported user report!");
        return outputStream;
    }

    private String getStateName(int state) {
        switch (state) {
            case 0: return "Available";
            case 1: return "Not Available";
            case 2: return "Waiting for recycling";
            case 3: return "Recycled";
            case 4: return "Assigned";
            case 5: return "Waiting for acceptance";
            case 6: return "Accepted";
            default: return "Unknown";
        }
    }

    private String escapeCsv(String value) {
        if (value == null) {
            return "";
        }
        if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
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
