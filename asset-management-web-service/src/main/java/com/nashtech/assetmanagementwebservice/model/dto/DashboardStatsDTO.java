package com.nashtech.assetmanagementwebservice.model.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DashboardStatsDTO {

	private long totalAssets;

	private long totalUsers;

	private long totalAssignments;

	private long activeAssignments;

	private long pendingReturns;

	private long totalDepartments;
}
