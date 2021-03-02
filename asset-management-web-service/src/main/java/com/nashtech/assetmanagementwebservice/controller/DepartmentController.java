package com.nashtech.assetmanagementwebservice.controller;

import com.nashtech.assetmanagementwebservice.model.dto.DepartmentDTO;
import com.nashtech.assetmanagementwebservice.model.request.CreateDepartmentRequest;
import com.nashtech.assetmanagementwebservice.model.request.UpdateDepartmentRequest;
import com.nashtech.assetmanagementwebservice.service.DepartmentService;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api/v1")
public class DepartmentController {

    private final DepartmentService departmentService;
    private static final Logger logger = LoggerFactory.getLogger(DepartmentController.class);

    @Autowired
    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @ApiOperation(value = "Get All Departments", response = DepartmentDTO.class, responseContainer = "List")
    @GetMapping(value = "/departments", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<DepartmentDTO>> getAllDepartments() {
        logger.info("Execute getAllDepartments() inside DepartmentController");
        List<DepartmentDTO> departments = departmentService.getAll();
        logger.info("Executed successful!");
        return ResponseEntity.ok(departments);
    }

    @ApiOperation(value = "Get A Department Using id", response = DepartmentDTO.class)
    @GetMapping(value = "/departments/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DepartmentDTO> getDepartment(@PathVariable Long id) {
        logger.info("Execute getDepartment() inside DepartmentController");
        DepartmentDTO department = departmentService.getById(id);
        logger.info("Executed successful!");
        return ResponseEntity.ok(department);
    }

    @ApiOperation(value = "Create A New Department", response = DepartmentDTO.class)
    @PostMapping(value = "/departments", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DepartmentDTO> createDepartment(@Valid @RequestBody CreateDepartmentRequest request) {
        logger.info("Execute createDepartment() inside DepartmentController");
        DepartmentDTO result = departmentService.create(request);
        logger.info("Executed successful!");
        return ResponseEntity.ok(result);
    }

    @ApiOperation(value = "Update A Department Using id", response = DepartmentDTO.class)
    @PutMapping(value = "/departments/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DepartmentDTO> updateDepartment(@PathVariable Long id,
                                                          @Valid @RequestBody UpdateDepartmentRequest request) {
        logger.info("Execute updateDepartment() inside DepartmentController");
        DepartmentDTO result = departmentService.update(id, request);
        logger.info("Executed successful!");
        return ResponseEntity.ok(result);
    }

    @ApiOperation(value = "Delete A Department Using id")
    @DeleteMapping(value = "/departments/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> deleteDepartment(@PathVariable Long id) {
        logger.info("Execute deleteDepartment() inside DepartmentController");
        departmentService.delete(id);
        logger.info("Executed successful!");
        return ResponseEntity.ok().build();
    }
}
