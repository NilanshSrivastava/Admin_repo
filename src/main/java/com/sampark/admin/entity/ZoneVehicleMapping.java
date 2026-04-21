package com.sampark.admin.entity;

import java.sql.Timestamp;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="zone_vehicle_mapping")
@Getter
@Setter
public class ZoneVehicleMapping {
	
	@Id
	@Column(name="row_id")
	private String rowId;
	@Column(name="zone_id")
	private String zoneId;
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
