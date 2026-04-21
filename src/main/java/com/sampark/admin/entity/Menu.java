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
@Table(name="cnm_menu_settings")
public class Menu {
@Column(name="customer_id")	
String customerId;
@Column(name="site_id")
String siteId;
@Column(name="live_grid_view")
Integer liveGridView;
@Column(name="fleet_productivity")
Integer fleetProductivity;
@Column(name="uptime_utilization")
Integer uptimeUtilization;
@Column(name="live_map")
Integer live_map;
@Column(name="id")
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
Integer id;
@Column(name="module_transition_time")
Integer moduleTransitionTime;
@Column(name="created_on")
Timestamp createdOn;
@Column(name="created_by")
String createdBy;
@Column(name="updated_on")
Timestamp updatedOn;
@Column(name="updated_by")
String updatedBy;
@Column(name="transition_enable")
Integer transitionEnable;

}
