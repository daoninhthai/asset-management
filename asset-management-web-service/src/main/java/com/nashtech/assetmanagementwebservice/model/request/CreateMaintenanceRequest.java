package com.nashtech.assetmanagementwebservice.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CreateMaintenanceRequest {

    @NotNull(message = "Asset ID is required")
    @ApiModelProperty(
            example = "1",
            notes = "Asset ID cannot be null",
            required = true
    )
    @JsonProperty("asset_id")
    private Integer assetId;

    @NotNull(message = "Type is required")
    @ApiModelProperty(
            example = "REPAIR",
            notes = "Type: REPAIR, UPGRADE, INSPECTION",
            required = true
    )
    @JsonProperty("type")
    private String type;

    @ApiModelProperty(
            example = "Replace hard drive",
            notes = "Description of the maintenance"
    )
    @JsonProperty("description")
    private String description;

    @NotNull(message = "Scheduled date is required")
    @ApiModelProperty(
            example = "2024-01-15",
            notes = "Scheduled date cannot be null",
            required = true
    )
    @JsonProperty("scheduled_date")
    private LocalDate scheduledDate;

    @ApiModelProperty(
            example = "150.00",
            notes = "Cost of maintenance"
    )
    @JsonProperty("cost")
    private BigDecimal cost;


    @ApiModelProperty(
            example = "John Doe",
            notes = "Person performing the maintenance"
    )
    @JsonProperty("performed_by")
    private String performedBy;
}
