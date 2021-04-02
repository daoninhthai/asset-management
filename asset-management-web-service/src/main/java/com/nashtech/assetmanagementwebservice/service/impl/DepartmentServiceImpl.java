package com.nashtech.assetmanagementwebservice.service.impl;

import com.nashtech.assetmanagementwebservice.entity.Department;
import com.nashtech.assetmanagementwebservice.exception.BadRequestException;
import com.nashtech.assetmanagementwebservice.exception.NotFoundException;
import com.nashtech.assetmanagementwebservice.model.dto.DepartmentDTO;
import com.nashtech.assetmanagementwebservice.model.mapper.DepartmentMapper;
import com.nashtech.assetmanagementwebservice.model.request.CreateDepartmentRequest;
import com.nashtech.assetmanagementwebservice.model.request.UpdateDepartmentRequest;
import com.nashtech.assetmanagementwebservice.repository.DepartmentRepository;
import com.nashtech.assetmanagementwebservice.service.DepartmentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private static final Logger logger = LoggerFactory.getLogger(DepartmentServiceImpl.class);

    @Autowired
    public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Override
    public List<DepartmentDTO> getAll() {
        logger.info("Attempting to get all Departments...");
        List<Department> departments = departmentRepository.findAll();
        logger.info("Successfully got " + departments.size() + " Departments!");
        return departments.stream()
                .map(DepartmentMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public DepartmentDTO getById(Long id) {
        logger.info("Attempting to find Department with id " + id + "...");
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Department not found with id: " + id));
        logger.info("Successfully found Department with id=" + department.getId() + ", name=" + department.getName() + "!");
        return DepartmentMapper.toDTO(department);
    }

    @Override
    public DepartmentDTO create(CreateDepartmentRequest request) {
        logger.info("Attempting to create new Department...");
        if (departmentRepository.existsByCode(request.getCode())) {
            throw new BadRequestException("Department with code " + request.getCode() + " already exists");
        }
        Department department = DepartmentMapper.toEntity(request);
        department = departmentRepository.save(department);
        logger.info("Successfully created Department with id=" + department.getId() + ", code=" + department.getCode() + "!");
        return DepartmentMapper.toDTO(department);
    }

    @Override
    public DepartmentDTO update(Long id, UpdateDepartmentRequest request) {
        logger.info("Attempting to update Department with id " + id + "...");
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Department not found with id: " + id));
        department.setName(request.getName());
        department.setDescription(request.getDescription());
        department = departmentRepository.save(department);
        logger.info("Successfully updated Department with id=" + department.getId() + ", name=" + department.getName() + "!");
        return DepartmentMapper.toDTO(department);
    }

    @Override
    public void delete(Long id) {
        logger.info("Attempting to delete Department with id " + id + "...");
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Department not found with id: " + id));
        if (department.getUsers() != null && !department.getUsers().isEmpty()) {
            throw new BadRequestException("Cannot delete department that has users assigned to it");
        }
        departmentRepository.delete(department);
        logger.info("Successfully deleted Department with id=" + id + "!");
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
