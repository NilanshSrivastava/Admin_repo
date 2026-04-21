package com.sampark.admin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.sampark.admin.entity.Menu;

import jakarta.transaction.Transactional;

public interface MenuRepository extends JpaRepository<Menu, Integer>{

	@Modifying 
	@Transactional
	@Query(value = "DELETE FROM cnm_menu_settings WHERE site_id = :siteId", nativeQuery = true)
	void deleteBySiteId(@Param("siteId") String siteId);

}
