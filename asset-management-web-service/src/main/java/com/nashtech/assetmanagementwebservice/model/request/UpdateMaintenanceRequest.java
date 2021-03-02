package com.nashtech.assetmanagementwebservice.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UpdateMaintenanceRequest {

    @ApiModelProperty(
            example = "REPAIR",
            notes = "Type: REPAIR, UPGRADE, INSPECTION"
    )
    @JsonProperty("type")
    private String type;

    @ApiModelProperty(
            example = "Replace hard drive",
            notes = "Description of the maintenance"
    )
    @JsonProperty("description")
    private String description;

    @ApiModelProperty(
            example = "2024-01-15",
            notes = "Scheduled date"
    )
    @JsonProperty("scheduled_date")
    private LocalDate scheduledDate;

    @ApiModelProperty(
            example = "2024-01-20",
            notes = "Completed date"
    )
    @JsonProperty("completed_date")
    private LocalDate completedDate;

    @ApiModelProperty(
            example = "150.00",
            notes = "Cost of maintenance"
    )
    @JsonProperty("cost")
    private BigDecimal cost;

    @ApiModelProperty(
            example = "COMPLETED",
            notes = "Status: PENDING, IN_PROGRESS, COMPLETED, CANCELLED"
    )
    @JsonProperty("status")
    private String status;

    @ApiModelProperty(
            example = "John Doe",
            notes = "Person performing the maintenance"
    )
    @JsonProperty("performed_by")
    private String performedBy;

    @ApiModelProperty(
            example = "Replaced with SSD 512GB",
            notes = "Additional notes"
    )
    @JsonProperty("notes")
    private String notes;
}
