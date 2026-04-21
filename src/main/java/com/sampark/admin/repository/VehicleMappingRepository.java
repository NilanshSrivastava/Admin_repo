package com.sampark.admin.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sampark.admin.entity.VehicleMapping;


public interface VehicleMappingRepository extends JpaRepository<VehicleMapping, String> {

}
