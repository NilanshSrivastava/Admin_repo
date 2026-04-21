package com.sampark.admin.dto;

import java.util.List;

import org.springframework.data.domain.Page;

import com.sampark.admin.entity.Admin;
import com.sampark.admin.entity.Site;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class ResponseObject {
	
	Admin admin;
	
	Site site;
	
	List<Admin> adminList;

	Page<Admin> getList;
	
	List<HelperDTO> subsiteCards;
	
	Long totalCount;
	
}
