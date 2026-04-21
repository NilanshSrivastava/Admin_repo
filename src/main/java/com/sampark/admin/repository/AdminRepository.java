package com.sampark.admin.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.sampark.admin.entity.Admin;

import jakarta.transaction.Transactional;

public interface AdminRepository extends JpaRepository<Admin, Integer> {

	@Modifying 
	@Transactional
	@Query(value = "DELETE FROM cnm_admin WHERE site_id = :siteId", nativeQuery = true)
	void deleteBySiteId(@Param("siteId") String siteId);
	

//	@Query(value="SELECT * FROM admin_data WHERE id BETWEEN 1 AND :num ",nativeQuery=true)
//	List<Admin> getDataByCount(@Param("num") BigInteger num);
//
//	@Query(value="SELECT MAX(customer_id) FROM admin_data",nativeQuery=true)
//	String findMaxCustomerId();

		}