package com.sampark.admin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.sampark.admin.entity.Vehicle;

import reactor.core.publisher.Flux;

public interface VehicleRepository extends JpaRepository<Vehicle, String> {

	
//	@Query(value="select * from vehicle where registration_no=:regNo and model_no=:modelNo and brand_name=:brandName and fuel_type=:fuelType",nativeQuery=true)
//	Flux<Vehicle> getVehicles(@Param("regNo") String regNo,@Param("modelNo") String modelNo,@Param("brandName") String brandName,@Param("fuelType") String fuelType);

}
