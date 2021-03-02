package com.nashtech.assetmanagementwebservice.model.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ChartDataDTO {

	private String label;

	private Long value;

	private String color;
}
