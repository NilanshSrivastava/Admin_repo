package com.sampark.admin.entity;

import java.sql.Timestamp;


import com.fasterxml.jackson.databind.JsonNode;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class RequestData {
	
	private Integer id;
	private Timestamp createdOn;
	private String createdBy;
	private Timestamp updatedOn;
	private String updatedBy;
	private String targetThresholdSettings;
	private JsonNode profileSettings;
	
	private String siteId;
	private String siteName;
	private Timestamp siteCreatedOn;
	private String siteManager;
	private String siteAddress;
	private String siteLat;
	private String siteLong;
	private String customerId;
	
	private Integer liveGridView;
	private Integer fleetProductivity;
	private Integer uptimeUtilization;
	private Integer live_map;
	private Integer moduleTransitionTime;
	private Integer transitionEnable;
	
    private String subsiteId;
    private String subsiteName;
    private String application;
    private String otherDetail;
    
    private String rowId;
    private String chassisNo;
    
    private Integer pageNo;
    private Integer limit;
    
    private String zoneId;
    private String zoneName;
    
	String registrationNo;
	String modelNo;
	String brandName;
	String fuelType;

}

