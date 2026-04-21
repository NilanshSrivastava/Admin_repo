package com.sampark.admin.entity;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="Vehicle")
@Getter
@Setter
public class Vehicle {
	@Id
	@Column(name="row_id")
	String rowId;
	@Column(name="site_id")
	String siteId;
	@Column(name="chassis_no")
	String chassisNo;
	@Column(name="registration_no")
	String registrationNo;
	@Column(name="model_no")
	String modelNo;
	@Column(name="brand_name")
	String brandName;
	@Column(name="fuel_type")
	String fuelType;
	@Column(name="created_on")
    Timestamp createdOn;
	@Column(name="created_by")
    String createdBy;
	@Column(name="updated_on")
    Timestamp updatedOn;
	@Column(name="updated_by")
    String updatedBy;

}
