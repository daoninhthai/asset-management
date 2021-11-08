package com.nashtech.assetmanagementwebservice.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CreateDepartmentRequest {

    @NotNull(message = "Code is required")
    @NotEmpty(message = "Code is required")
    @ApiModelProperty(
            example = "IT",
            notes = "Department code cannot be empty",
            required = true
    )
    @JsonProperty("code")
    private String code;

    @NotNull(message = "Name is required")
    @NotEmpty(message = "Name is required")
    @ApiModelProperty(
            example = "Information Technology",
            notes = "Department name cannot be empty",
            required = true
    )
    @JsonProperty("name")
    private String name;


    @ApiModelProperty(
            example = "IT Department",
            notes = "Department description"
    )
    @JsonProperty("description")
    private String description;

}
