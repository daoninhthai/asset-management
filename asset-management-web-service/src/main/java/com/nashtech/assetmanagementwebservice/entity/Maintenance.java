package com.nashtech.assetmanagementwebservice.entity;

import lombok.*;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
@Table(name = "maintenance")
public class Maintenance {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne()
	@JoinColumn(name = "asset_id")
	private Asset asset;

	@Column(name = "type")
	private String type;

	@Column(name = "description")
	private String description;

	@Column(name = "scheduled_date")
	private LocalDate scheduledDate;

	@Column(name = "completed_date")
	private LocalDate completedDate;

	@Column(name = "cost", precision = 12, scale = 2)
	private BigDecimal cost;

	@Column(name = "status")
	private String status;

	@Column(name = "performed_by")
	private String performedBy;


	@Column(name = "created_date")
	@Temporal(TemporalType.TIMESTAMP)
	private Date createdDate;

	@Column(name = "notes")
	private String notes;

	@PrePersist
	protected void onCreate() {
		createdDate = new Date();
		if (status == null) {
			status = "PENDING";
		}
	}
}
