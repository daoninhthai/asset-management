package com.nashtech.assetmanagementwebservice.service.impl;

import com.nashtech.assetmanagementwebservice.entity.Asset;
import com.nashtech.assetmanagementwebservice.entity.Maintenance;
import com.nashtech.assetmanagementwebservice.exception.BadRequestException;
import com.nashtech.assetmanagementwebservice.exception.NotFoundException;
import com.nashtech.assetmanagementwebservice.model.dto.MaintenanceDTO;
import com.nashtech.assetmanagementwebservice.model.mapper.MaintenanceMapper;
import com.nashtech.assetmanagementwebservice.model.request.CreateMaintenanceRequest;
import com.nashtech.assetmanagementwebservice.model.request.UpdateMaintenanceRequest;
import com.nashtech.assetmanagementwebservice.repository.AssetRepository;
import com.nashtech.assetmanagementwebservice.repository.MaintenanceRepository;
import com.nashtech.assetmanagementwebservice.service.MaintenanceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class MaintenanceServiceImpl implements MaintenanceService {

    private final MaintenanceRepository maintenanceRepository;
    private final AssetRepository assetRepository;
    private static final Logger logger = LoggerFactory.getLogger(MaintenanceServiceImpl.class);

    private static final List<String> VALID_TYPES = Arrays.asList("REPAIR", "UPGRADE", "INSPECTION");
    private static final List<String> VALID_STATUSES = Arrays.asList("PENDING", "IN_PROGRESS", "COMPLETED", "CANCELLED");

    @Autowired
    public MaintenanceServiceImpl(MaintenanceRepository maintenanceRepository,
                                  AssetRepository assetRepository) {
        this.maintenanceRepository = maintenanceRepository;
        this.assetRepository = assetRepository;
    }

    @Override
    public List<MaintenanceDTO> getAll() {
        logger.info("Attempting to get all Maintenance records...");
        List<Maintenance> maintenances = maintenanceRepository.findAll();
        logger.info("Successfully got " + maintenances.size() + " Maintenance records!");
        return maintenances.stream()
                .map(MaintenanceMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public MaintenanceDTO getById(Long id) {
        logger.info("Attempting to find Maintenance with id " + id + "...");
        Maintenance maintenance = maintenanceRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Maintenance record not found with id: " + id));
        logger.info("Successfully found Maintenance with id=" + maintenance.getId() + "!");
        return MaintenanceMapper.toDTO(maintenance);
    }

    @Override
    public List<MaintenanceDTO> getByAssetId(int assetId) {
        logger.info("Attempting to find Maintenance records for asset id " + assetId + "...");
        List<Maintenance> maintenances = maintenanceRepository.findByAssetId(assetId);
        logger.info("Successfully got " + maintenances.size() + " Maintenance records for asset id " + assetId + "!");
        return maintenances.stream()
                .map(MaintenanceMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<MaintenanceDTO> getByStatus(String status) {
        logger.info("Attempting to find Maintenance records with status " + status + "...");
        List<Maintenance> maintenances = maintenanceRepository.findByStatus(status);
        logger.info("Successfully got " + maintenances.size() + " Maintenance records!");
        return maintenances.stream()
                .map(MaintenanceMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<MaintenanceDTO> getByScheduledDateBetween(LocalDate startDate, LocalDate endDate) {
        logger.info("Attempting to find Maintenance records between " + startDate + " and " + endDate + "...");
        List<Maintenance> maintenances = maintenanceRepository.findByScheduledDateBetween(startDate, endDate);
        logger.info("Successfully got " + maintenances.size() + " Maintenance records!");
        return maintenances.stream()
                .map(MaintenanceMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public MaintenanceDTO create(CreateMaintenanceRequest request) {
        logger.info("Attempting to create new Maintenance record...");
        if (request.getAssetId() == null) {
            throw new BadRequestException("Asset id can not be null");
        }
        if (!VALID_TYPES.contains(request.getType())) {
            throw new BadRequestException("Invalid maintenance type. Valid types: " + VALID_TYPES);
        }
        Asset asset = assetRepository.getById(request.getAssetId());
        Maintenance maintenance = MaintenanceMapper.toEntity(request);
        maintenance.setAsset(asset);
        maintenance = maintenanceRepository.save(maintenance);
        logger.info("Successfully created Maintenance with id=" + maintenance.getId() + "!");
        return MaintenanceMapper.toDTO(maintenance);
    }

    @Override
    public MaintenanceDTO update(Long id, UpdateMaintenanceRequest request) {
        logger.info("Attempting to update Maintenance with id " + id + "...");
        Maintenance maintenance = maintenanceRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Maintenance record not found with id: " + id));
        if (request.getType() != null) {
            if (!VALID_TYPES.contains(request.getType())) {
                throw new BadRequestException("Invalid maintenance type. Valid types: " + VALID_TYPES);
            }
            maintenance.setType(request.getType());
        }
        if (request.getStatus() != null) {
            if (!VALID_STATUSES.contains(request.getStatus())) {
                throw new BadRequestException("Invalid status. Valid statuses: " + VALID_STATUSES);
            }
            maintenance.setStatus(request.getStatus());
        }
        if (request.getDescription() != null) {
            maintenance.setDescription(request.getDescription());
        }
        if (request.getScheduledDate() != null) {
            maintenance.setScheduledDate(request.getScheduledDate());
        }
        if (request.getCompletedDate() != null) {
            maintenance.setCompletedDate(request.getCompletedDate());
        }
        if (request.getCost() != null) {
            maintenance.setCost(request.getCost());
        }
        if (request.getPerformedBy() != null) {
            maintenance.setPerformedBy(request.getPerformedBy());
        }
        if (request.getNotes() != null) {
            maintenance.setNotes(request.getNotes());
        }
        maintenance = maintenanceRepository.save(maintenance);
        logger.info("Successfully updated Maintenance with id=" + maintenance.getId() + "!");
        return MaintenanceMapper.toDTO(maintenance);
    }

    @Override
    public void delete(Long id) {
        logger.info("Attempting to delete Maintenance with id " + id + "...");
        Maintenance maintenance = maintenanceRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Maintenance record not found with id: " + id));
        if ("IN_PROGRESS".equals(maintenance.getStatus())) {
            throw new BadRequestException("Cannot delete maintenance record that is in progress");
        }
        maintenanceRepository.delete(maintenance);
        logger.info("Successfully deleted Maintenance with id=" + id + "!");
    }
}
