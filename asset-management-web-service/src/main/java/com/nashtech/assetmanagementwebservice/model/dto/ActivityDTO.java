package com.nashtech.assetmanagementwebservice.model.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ActivityDTO {

	private Long id;

	private String type;

	private String description;

	private String performer;

	private LocalDateTime timestamp;
}
