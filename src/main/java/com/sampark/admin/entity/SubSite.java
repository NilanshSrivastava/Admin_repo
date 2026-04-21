package com.sampark.admin.entity;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name="site_master_subsites")
public class SubSite {

	@Id
	@Column(name="subsite_id")
    private String subsiteId;
	@Column(name="site_id")
    private String siteId;
	@Column(name="subsite_name")
    private String subsiteName;
	@Column(name="application")
    private String application;
	@Column(name="other_detail")
    private String otherDetail;
	@Column(name="created_on")
    private Timestamp createdOn;
	@Column(name="created_by")
    private String createdBy;
	@Column(name="updated_on")
    private Timestamp updatedOn;
	@Column(name="updated_by")
    private String updatedBy;


}
