package com.nashtech.assetmanagementwebservice.model.dto;

import lombok.*;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentDTO {

	private Long id;

	private String code;

	private String name;

	private String description;


	private Date createdDate;

	private Date updatedDate;

	private int userCount;
}
