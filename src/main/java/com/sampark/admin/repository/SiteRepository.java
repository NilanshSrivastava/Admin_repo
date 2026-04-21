package com.sampark.admin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sampark.admin.entity.Site;

public interface SiteRepository extends JpaRepository<Site, String> {

	@Query(value="select max(site_id) from site_master",nativeQuery=true)
	String findMaxSiteId();

}
