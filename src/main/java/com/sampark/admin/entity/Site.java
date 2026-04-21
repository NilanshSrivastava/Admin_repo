package com.sampark.admin.entity;

import java.sql.Timestamp;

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
@Table(name="site_master")
public class Site {
	@Id
	@Column(name="site_id")
	private String siteId;
	@Column(name="site_name")
	private String siteName;
	@Column(name="site_created_on")
	private Timestamp siteCreatedOn;
	@Column(name="site_manager")
	private String siteManager;
	@Column(name="site_address")
	private String siteAddress;
	@Column(name="site_lat")
	private String siteLat;
	@Column(name="site_long")
	private String siteLong;
	@Column(name="customer_id")
	private String customerId;
}
