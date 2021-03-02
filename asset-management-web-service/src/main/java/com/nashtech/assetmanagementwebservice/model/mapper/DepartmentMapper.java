package com.nashtech.assetmanagementwebservice.model.mapper;

import com.nashtech.assetmanagementwebservice.entity.Department;
import com.nashtech.assetmanagementwebservice.model.dto.DepartmentDTO;
import com.nashtech.assetmanagementwebservice.model.request.CreateDepartmentRequest;
import org.springframework.stereotype.Component;

@Component
public class DepartmentMapper {

	public static DepartmentDTO toDTO(Department department) {
		DepartmentDTO dto = new DepartmentDTO();
		dto.setId(department.getId());
		dto.setCode(department.getCode());
		dto.setName(department.getName());
		dto.setDescription(department.getDescription());
		dto.setCreatedDate(department.getCreatedDate());
		dto.setUpdatedDate(department.getUpdatedDate());
		if (department.getUsers() != null) {
			dto.setUserCount(department.getUsers().size());
		} else {
			dto.setUserCount(0);
		}
		return dto;
	}

	public static Department toEntity(CreateDepartmentRequest request) {
		Department department = new Department();
		department.setCode(request.getCode());
		department.setName(request.getName());
		department.setDescription(request.getDescription());
		return department;
	}
}
