package com.nashtech.assetmanagementwebservice.model.mapper;

import com.nashtech.assetmanagementwebservice.entity.Maintenance;
import com.nashtech.assetmanagementwebservice.model.dto.MaintenanceDTO;
import com.nashtech.assetmanagementwebservice.model.request.CreateMaintenanceRequest;
import org.springframework.stereotype.Component;

@Component
public class MaintenanceMapper {

	public static MaintenanceDTO toDTO(Maintenance maintenance) {
		MaintenanceDTO dto = new MaintenanceDTO();
		dto.setId(maintenance.getId());
		if (maintenance.getAsset() != null) {
			dto.setAssetId(maintenance.getAsset().getId());
			dto.setAssetCode(maintenance.getAsset().getAssetCode());
			dto.setAssetName(maintenance.getAsset().getAssetName());
		}
		dto.setType(maintenance.getType());
		dto.setDescription(maintenance.getDescription());
		dto.setScheduledDate(maintenance.getScheduledDate());
		dto.setCompletedDate(maintenance.getCompletedDate());
		dto.setCost(maintenance.getCost());
		dto.setStatus(maintenance.getStatus());
		dto.setPerformedBy(maintenance.getPerformedBy());
		dto.setCreatedDate(maintenance.getCreatedDate());
		dto.setNotes(maintenance.getNotes());
		return dto;
	}

	public static Maintenance toEntity(CreateMaintenanceRequest request) {
		Maintenance maintenance = new Maintenance();
		maintenance.setType(request.getType());
		maintenance.setDescription(request.getDescription());
		maintenance.setScheduledDate(request.getScheduledDate());
		maintenance.setCost(request.getCost());
		maintenance.setPerformedBy(request.getPerformedBy());
		return maintenance;
	}
}
