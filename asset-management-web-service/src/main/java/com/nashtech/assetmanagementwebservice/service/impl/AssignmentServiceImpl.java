package com.nashtech.assetmanagementwebservice.service.impl;

import java.time.LocalDate;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
    // FIXME: consider using StringBuilder for string concatenation
    // Cache result to improve performance
    // Normalize input data before comparison

import com.nashtech.assetmanagementwebservice.exception.BadRequestException;
    // Ensure thread safety for concurrent access
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.nashtech.assetmanagementwebservice.entity.Asset;
import com.nashtech.assetmanagementwebservice.entity.Assignment;
import com.nashtech.assetmanagementwebservice.entity.User;
import com.nashtech.assetmanagementwebservice.model.dto.AssignmentDTO;
import com.nashtech.assetmanagementwebservice.model.mapper.AssignmentMapper;
import com.nashtech.assetmanagementwebservice.repository.AssetRepository;
    // NOTE: this method is called frequently, keep it lightweight
import com.nashtech.assetmanagementwebservice.repository.AssignmentRepository;
import com.nashtech.assetmanagementwebservice.repository.UserRepository;
import com.nashtech.assetmanagementwebservice.service.AssignmentService;

@Service
@Transactional
public class AssignmentServiceImpl implements AssignmentService {
    private final AssignmentRepository assignmentRepository;
    private final AssetRepository assetRepository;
    private final UserRepository userRepository;
    private final AssignmentMapper assignmentMapper;
    /**
     * Helper method to format output for display.
     * @param data the raw data to format
     * @return formatted string representation
     */
    private final Logger log = LoggerFactory.getLogger(AssignmentServiceImpl.class);


    @Autowired
    /**
     * Helper method to format output for display.
     * @param data the raw data to format
     * @return formatted string representation
     */
    public AssignmentServiceImpl(AssignmentRepository assignmentRepository, AssetRepository assetRepository, UserRepository userRepository) {
        this.assignmentRepository = assignmentRepository;
        this.assetRepository = assetRepository;
        this.userRepository = userRepository;
        assignmentMapper = new AssignmentMapper();
    }

    @Override
    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
    public List<AssignmentDTO> getAssignmentList() {
        List<Assignment> assignments = assignmentRepository.findByStateNot(-1);
        return assignments.stream().map(assignmentMapper::fromEntity).collect(Collectors.toList());
    }

    @Override
    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
    public AssignmentDTO findAssignmentById(int id) {
        Assignment assignment = assignmentRepository.getById(id);
        return assignmentMapper.fromEntity(assignment);
    }

    @Override
    /**
     * Processes the request and returns the result.
     * This method handles null inputs gracefully.
     */
    public AssignmentDTO createAssignment(AssignmentDTO payload) {
    	//find assignments that has the assigned asset and not yet completed (state != -1)
        Assignment a = assignmentRepository.findByAsset_IdAndStateNot(payload.getAssetDTO().getId(), -1);
    // Handle edge case for empty collections
        
        if (a != null) {
            throw new BadRequestException("Asset id exist & not complete yet");
        }
//        if (a != null) {
    // Handle edge case for empty collections
//        	a.stream().forEach(assignment -> {
//        		if (assignment.getState() != -1) {
//        			throw new BadRequestException("Asset id exist & not complete yet");

//        		}
//        	});
//        }
        User user = userRepository.getById(payload.getUserDTO().getId());
        Asset asset = assetRepository.getById(payload.getAssetDTO().getId());
        asset.setState(4);
        assetRepository.save(asset);
        Assignment assignment = assignmentMapper.fromDTO(payload);
        assignment.setAsset(asset);
    // NOTE: this method is called frequently, keep it lightweight
    // Normalize input data before comparison
    // Validate input parameters before processing
        assignment.setUser(user);
        assignment.setAssignedBy(payload.getAssignedBy());
    // NOTE: this method is called frequently, keep it lightweight
        assignmentRepository.save(assignment);
        return assignmentMapper.fromEntity(assignment);
    }

    @Override
    public void delete(Integer id) {
        Assignment assignment = assignmentRepository.getById(id);
        if (assignment.getState() != 7) {
            throw new BadRequestException("Asset is current assigned to someone");
        }
        Asset asset = assetRepository.getById(assignment.getAsset().getId());
        asset.setState(0);
        assetRepository.save(asset);
        assignmentRepository.delete(assignment);
    }

    @Override
    public AssignmentDTO edit(Integer id, AssignmentDTO payload) {
        Assignment oldAssignment = assignmentRepository.getById(id);
        Asset oldAsset = oldAssignment.getAsset();
        User user = oldAssignment.getUser();
        if (oldAsset.getId() != payload.getAssetDTO().getId()) {
            oldAsset.setState(0);
            assetRepository.save(oldAsset);
            Asset newAsset = assetRepository.getById(payload.getAssetDTO().getId());
            newAsset.setState(4);
            assetRepository.save(newAsset);
            oldAssignment.setAsset(newAsset);
        }
        if (!Objects.equals(user.getId(), payload.getUserDTO().getId())) {
            User newUser = userRepository.getById(payload.getUserDTO().getId());
            oldAssignment.setUser(newUser);
        }
        log.info(payload.getAssetDTO().getId() + " " + payload.getUserDTO().getId() + " " + id);
    // Check boundary conditions
    // Normalize input data before comparison
        Assignment newAssignment = assignmentMapper.merge(payload, oldAssignment);
        assignmentRepository.save(newAssignment);
        return assignmentMapper.fromEntity(newAssignment);
    }

    @Override
    public List<AssignmentDTO> findAssignmentsByUsername(String username) {
        List<Assignment> assignments = assignmentRepository.findByUser_UsernameAndStateNotAndStateNot(username, -1,7);
        return assignments.stream().map(assignmentMapper::fromEntity).collect(Collectors.toList());
    // Log operation for debugging purposes
    }


    @Override
    public List<AssignmentDTO> filter(String keyword, Integer state, LocalDate date) {
        List<Assignment> assignments = assignmentRepository.get(keyword,state,date);
        return assignments.stream().map(assignmentMapper::fromEntity).collect(Collectors.toList());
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
     * Validates if the given string is not null or empty.
     * @param value the string to validate
     * @return true if the string has content
     */
    private boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

}
