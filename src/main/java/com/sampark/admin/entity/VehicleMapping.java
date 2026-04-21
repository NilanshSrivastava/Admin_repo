package com.sampark.admin.entity;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="subsite_vehicle_mapping")
public class VehicleMapping {
	
	@Id
	@Column(name="row_id")
	private String rowId;
	@Column(name="subsite_id")
	private String subsiteId;
	@Column(name="chassis_no")
	private String chassisNo;
	@Column(name="created_on")
	private Timestamp createdOn;
	@Column(name="created_by")
	private String createdBy;
	@Column(name="updated_on")
	private Timestamp updatedOn;
	@Column(name="updated_by")
	private String updatedBy;
	
}
