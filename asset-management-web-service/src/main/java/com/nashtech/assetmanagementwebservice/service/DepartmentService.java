package com.nashtech.assetmanagementwebservice.service;

import com.nashtech.assetmanagementwebservice.model.dto.DepartmentDTO;
import com.nashtech.assetmanagementwebservice.model.request.CreateDepartmentRequest;
import com.nashtech.assetmanagementwebservice.model.request.UpdateDepartmentRequest;

import java.util.List;

public interface DepartmentService {

    List<DepartmentDTO> getAll();

    DepartmentDTO getById(Long id);

    DepartmentDTO create(CreateDepartmentRequest request);

    DepartmentDTO update(Long id, UpdateDepartmentRequest request);

    void delete(Long id);
}
