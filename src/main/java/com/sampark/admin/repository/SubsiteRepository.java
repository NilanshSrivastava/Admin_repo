package com.sampark.admin.repository;

import java.sql.Timestamp;

import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.sampark.admin.dto.HelperDTO;
import com.sampark.admin.entity.SubSite;

import jakarta.transaction.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
public interface SubsiteRepository extends JpaRepository<SubSite, String>{

	@Query(value="select max(subsite_id) from site_master_subsites",nativeQuery=true)
	String findMaxSiteId();

	@Query(value="select * from site_master_subsites where site_id=:siteId and subsite_id=:subsiteId limit 1",nativeQuery=true)
	SubSite findBySiteIdAndSubsiteId(@Param("siteId") String siteId , @Param("subsiteId") String subsiteId);

	@Modifying 
	@Transactional
	@Query(value = "DELETE FROM site_master_subsites WHERE site_id = :siteId", nativeQuery = true)
	void deleteBySiteId(@Param("siteId") String siteId);

//	@Query(value="select ss.subsite_name,z.zone_name,ss.created_on,ss.created_by "
//			+ " from site_master_subsites ss "
//			+ " join site_master_zones z on z.site_id=ss.site_id "
//			+ " where ss.subsite_name='null' or ss.subsite_name=:subsiteName "
//			+ " and z.zone_name='null' or z.zone_name=:zoneName "
//			+ " and ss.created_on='null' or ss.created_on=:createdOn "
//			+ " and ss.created_by='null' or ss.created_by=:createdBy ",nativeQuery=true)
//	Flux<HelperDTO> fetchSubsites(@Param("subsiteName") String subsiteName,@Param("zoneName") String zoneName,@Param("createdOn") Timestamp createdOn,@Param("createdBy") String createdBy);
//
//	@Query(value="select count(*) from subsite_vehicle_mapping svm "
//			+ " join site_master_subsites ss on ss.subsite_id = svm.subsite_id "
//			+ " join site_master_zones z on z.site_id=ss.site_id "
//			+ " where ss.subsite_name='null' or ss.subsite_name=:subsiteName "
//			+ " and z.zone_name='null' or z.zone_name=:zoneName "
//			+ " and ss.created_on='null' or ss.created_on=:createdOn "
//			+ " and ss.created_by='null' or ss.created_by=:createdBy ",nativeQuery=true)
//	Mono<Long> fetchVehicleCount(@Param("subsiteName") String subsiteName,@Param("zoneName") String zoneName,@Param("createdOn") Timestamp createdOn,@Param("createdBy") String createdBy);

}
