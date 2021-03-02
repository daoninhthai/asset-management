package com.nashtech.assetmanagementwebservice.model.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MaintenanceDTO {

	private Long id;

	private int assetId;

	private String assetCode;

	private String assetName;

	private String type;

	private String description;

	private LocalDate scheduledDate;

	private LocalDate completedDate;

	private BigDecimal cost;

	private String status;

	private String performedBy;

	private Date createdDate;

	private String notes;
}
