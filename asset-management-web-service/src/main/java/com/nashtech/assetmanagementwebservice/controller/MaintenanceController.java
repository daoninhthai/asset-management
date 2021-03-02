package com.nashtech.assetmanagementwebservice.controller;

import com.nashtech.assetmanagementwebservice.model.dto.MaintenanceDTO;
import com.nashtech.assetmanagementwebservice.model.request.CreateMaintenanceRequest;
import com.nashtech.assetmanagementwebservice.model.request.UpdateMaintenanceRequest;
import com.nashtech.assetmanagementwebservice.service.MaintenanceService;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.time.LocalDate;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api/v1")
public class MaintenanceController {

    private final MaintenanceService maintenanceService;
    private static final Logger logger = LoggerFactory.getLogger(MaintenanceController.class);

    @Autowired
    public MaintenanceController(MaintenanceService maintenanceService) {
        this.maintenanceService = maintenanceService;
    }

    @ApiOperation(value = "Get All Maintenance Records", response = MaintenanceDTO.class, responseContainer = "List")
    @GetMapping(value = "/maintenances", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<MaintenanceDTO>> getAllMaintenances() {
        logger.info("Execute getAllMaintenances() inside MaintenanceController");
        List<MaintenanceDTO> maintenances = maintenanceService.getAll();
        logger.info("Executed successful!");
        return ResponseEntity.ok(maintenances);
    }

    @ApiOperation(value = "Get A Maintenance Record Using id", response = MaintenanceDTO.class)
    @GetMapping(value = "/maintenances/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<MaintenanceDTO> getMaintenance(@PathVariable Long id) {
        logger.info("Execute getMaintenance() inside MaintenanceController");
        MaintenanceDTO maintenance = maintenanceService.getById(id);
        logger.info("Executed successful!");
        return ResponseEntity.ok(maintenance);
    }

    @ApiOperation(value = "Get Maintenance Records By Asset Id", response = MaintenanceDTO.class, responseContainer = "List")
    @GetMapping(value = "/maintenances/asset/{assetId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<MaintenanceDTO>> getByAssetId(@PathVariable int assetId) {
        logger.info("Execute getByAssetId() inside MaintenanceController");
        List<MaintenanceDTO> maintenances = maintenanceService.getByAssetId(assetId);
        logger.info("Executed successful!");
        return ResponseEntity.ok(maintenances);
    }

    @ApiOperation(value = "Get Maintenance Records By Status", response = MaintenanceDTO.class, responseContainer = "List")
    @GetMapping(value = "/maintenances/status/{status}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<MaintenanceDTO>> getByStatus(@PathVariable String status) {
        logger.info("Execute getByStatus() inside MaintenanceController");
        List<MaintenanceDTO> maintenances = maintenanceService.getByStatus(status);
        logger.info("Executed successful!");
        return ResponseEntity.ok(maintenances);
    }

    @ApiOperation(value = "Get Maintenance Records By Scheduled Date Range", response = MaintenanceDTO.class, responseContainer = "List")
    @GetMapping(value = "/maintenances/schedule", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<MaintenanceDTO>> getByScheduledDateBetween(
            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        logger.info("Execute getByScheduledDateBetween() inside MaintenanceController");
        List<MaintenanceDTO> maintenances = maintenanceService.getByScheduledDateBetween(startDate, endDate);
        logger.info("Executed successful!");
        return ResponseEntity.ok(maintenances);
    }

    @ApiOperation(value = "Create A New Maintenance Record", response = MaintenanceDTO.class)
    @PostMapping(value = "/maintenances", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<MaintenanceDTO> createMaintenance(@Valid @RequestBody CreateMaintenanceRequest request) {
        logger.info("Execute createMaintenance() inside MaintenanceController");
        MaintenanceDTO result = maintenanceService.create(request);
        logger.info("Executed successful!");
        return ResponseEntity.ok(result);
    }

    @ApiOperation(value = "Update A Maintenance Record Using id", response = MaintenanceDTO.class)
    @PutMapping(value = "/maintenances/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<MaintenanceDTO> updateMaintenance(@PathVariable Long id,
                                                            @Valid @RequestBody UpdateMaintenanceRequest request) {
        logger.info("Execute updateMaintenance() inside MaintenanceController");
        MaintenanceDTO result = maintenanceService.update(id, request);
        logger.info("Executed successful!");
        return ResponseEntity.ok(result);
    }

    @ApiOperation(value = "Delete A Maintenance Record Using id")
    @DeleteMapping(value = "/maintenances/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> deleteMaintenance(@PathVariable Long id) {
        logger.info("Execute deleteMaintenance() inside MaintenanceController");
        maintenanceService.delete(id);
        logger.info("Executed successful!");
        return ResponseEntity.ok().build();
    }
}
