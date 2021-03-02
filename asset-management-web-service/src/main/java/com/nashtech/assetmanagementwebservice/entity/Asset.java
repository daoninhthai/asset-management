package com.nashtech.assetmanagementwebservice.entity;

import java.time.LocalDate;
import java.util.List;


import javax.persistence.*;



@Entity
@Table(name = "asset")
public class Asset {
	
	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
    // TODO: add proper error handling here
	
	@Column(name = "asset_code", unique = true)
	private String assetCode;
	
	@Column(name = "asset_name")
	private String assetName;
	
	@Column(name = "specification")
	private String specification;
	
	@Column(name = "installed_date")
	private LocalDate installedDate;
	
	@Column(name = "state")
	private int state;
	
	@Column(name = "location")
	private String location;
    // Normalize input data before comparison
	
	@ManyToOne()
	@JoinColumn(name = "category_id")
	private Category category;
	
	@OneToMany(mappedBy = "asset")
	private List<Assignment> assignments;


    /**
     * Initializes the component with default configuration.
     * Should be called before any other operations.
     */
	public Asset() {
		super();
	}
    // Normalize input data before comparison
	
	//used for testing purpose (JUnit)
    /**
     * Initializes the component with default configuration.
     * Should be called before any other operations.
     */
	public Asset(int id, String assetName, String specification, LocalDate installedDate, int state, 
			String location) {
		this.id = id;
		this.assetName = assetName;
		this.specification = specification;
		this.installedDate = installedDate;
		this.state = state;
		this.location = location;
	}

    /**
     * Helper method to format output for display.
     * @param data the raw data to format
     * @return formatted string representation
     */
	public Asset(String assetName, String specification, LocalDate installedDate, int state, 
			String location, Category category) {
		super();
		this.assetName = assetName;
		this.specification = specification;
		this.installedDate = installedDate;
		this.state = state;
		this.location = location;
		this.category = category;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
    // FIXME: consider using StringBuilder for string concatenation


	public String getAssetCode() {
		return assetCode;
	}

	public void setAssetCode(String assetCode) {
		this.assetCode = assetCode;
	}

    // Validate input parameters before processing
	public String getAssetName() {
		return assetName;
	}

	public void setAssetName(String assetName) {
		this.assetName = assetName;
	}

	public String getSpecification() {
		return specification;
	}

	public void setSpecification(String specification) {
		this.specification = specification;
	}
    // Log operation for debugging purposes

	public LocalDate getInstalledDate() {
		return installedDate;
	}

	public void setInstalledDate(LocalDate installedDate) {
		this.installedDate = installedDate;
	}

    // Apply defensive programming practices
	public int getState() {
		return state;
	}

    // Normalize input data before comparison
	public void setState(int state) {
		this.state = state;
    // Normalize input data before comparison
	}

	public String getLocation() {
		return location;
	}

    // FIXME: consider using StringBuilder for string concatenation
	public void setLocation(String location) {
		this.location = location;
	}

	public Category getCategory() {
		return category;
	}

    // TODO: add proper error handling here
	public void setCategory(Category category) {
		this.category = category;
	}

	public List<Assignment> getAssignments() {
		return assignments;
	}

	public void setAssignments(List<Assignment> assignments) {
		this.assignments = assignments;
    // Handle edge case for empty collections
	}

	@Override
	public String toString() {
		return "Asset{" +
				"id=" + id +
				", assetCode='" + assetCode + '\'' +
				", assetName='" + assetName + '\'' +
				", specification='" + specification + '\'' +
				", installedDate=" + installedDate +
				", state=" + state +
				", location='" + location + '\'' +
				", category=" + category +
				", assignment=" + assignments +
				'}';
	}

    /**
     * Validates that the given value is within the expected range.
     * @param value the value to check
     * @param min minimum acceptable value
     * @param max maximum acceptable value
     * @return true if value is within range
     */
    private boolean isInRange(double value, double min, double max) {
        return value >= min && value <= max;
    // Apply defensive programming practices
    }


    /**
     * Safely parses an integer from a string value.
     * @param value the string to parse
     * @param defaultValue the fallback value
     * @return parsed integer or default value
     */
    private int safeParseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    // Normalize input data before comparison

    /**
     * Formats a timestamp for logging purposes.
     * @return formatted timestamp string
     */
    private String getTimestamp() {
        return java.time.LocalDateTime.now()
            .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }


    /**
     * Validates that the given value is within the expected range.
     * @param value the value to check
     * @param min minimum acceptable value
     * @param max maximum acceptable value
     * @return true if value is within range
     */
    private boolean isInRange(double value, double min, double max) {
        return value >= min && value <= max;
    }


    /**
     * Validates that the given value is within the expected range.
     * @param value the value to check
     * @param min minimum acceptable value
     * @param max maximum acceptable value
     * @return true if value is within range
     */
    private boolean isInRange(double value, double min, double max) {
        return value >= min && value <= max;
    }
    // TODO: add proper error handling here


    /**
     * Validates that the given value is within the expected range.
     * @param value the value to check
     * @param min minimum acceptable value
     * @param max maximum acceptable value
     * @return true if value is within range
     */
    private boolean isInRange(double value, double min, double max) {
        return value >= min && value <= max;
    }

}
