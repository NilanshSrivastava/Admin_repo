package com.sampark.admin.entity;

import java.sql.Timestamp;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.json.JSONObject;

import com.fasterxml.jackson.databind.JsonNode;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="cnm_admin")
public class Admin {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id")
	private Integer id;
	@Column(name="customer_id")
	private String customerId;
	@Column(name="site_id")
	private String siteId;
	@Column(name="target_threshold_settings")
	@JdbcTypeCode(SqlTypes.JSON)
    private JsonNode targetThresholdSettings;
	@Column(name="profile_settings")
	@JdbcTypeCode(SqlTypes.JSON)
    private JsonNode profileSettings;
	@Column(name="created_on")
	private Timestamp createdOn;
	@Column(name="created_by")
	private String createdBy;
	@Column(name="updated_on")
	private Timestamp updatedOn;
	@Column(name="updated_by")
	private String updatedBy;
	

}
