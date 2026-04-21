package com.sampark.admin.service.impl;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Timestamp;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sampark.admin.dto.HelperDTO;
import com.sampark.admin.dto.Response;
import com.sampark.admin.dto.ResponseBuilder;
import com.sampark.admin.dto.ResponseObject;
import com.sampark.admin.entity.Admin;
import com.sampark.admin.entity.InputRequest;
import com.sampark.admin.entity.Menu;
import com.sampark.admin.entity.RequestData;
import com.sampark.admin.entity.Site;
import com.sampark.admin.entity.SubSite;
import com.sampark.admin.entity.Vehicle;
import com.sampark.admin.entity.VehicleMapping;
import com.sampark.admin.entity.Zone;
import com.sampark.admin.entity.ZoneVehicleMapping;
import com.sampark.admin.repository.AdminRepository;
import com.sampark.admin.repository.MenuRepository;
import com.sampark.admin.repository.SiteRepository;
import com.sampark.admin.repository.SubsiteRepository;
import com.sampark.admin.repository.VehicleMappingRepository;
import com.sampark.admin.repository.VehicleRepository;
import com.sampark.admin.repository.ZoneRepository;
import com.sampark.admin.repository.ZoneVehicleMappingRepository;
import com.sampark.admin.service.SiteService;
import com.sampark.admin.token.MetaDataDetails;
import reactor.core.publisher.Mono;
import java.io.File;
import java.io.FileInputStream;

@Service
public class SiteServiceImpl implements SiteService {

    @Autowired
    private SiteRepository siteRepository;
    
    @Autowired
    private ZoneRepository zoneRepository;

    @Autowired
    private MenuRepository menuRepository;

    @Autowired
    private AdminRepository adminRepository;
    
    @Autowired
    private SubsiteRepository subSiteRepository;
    
    @Autowired
    private ZoneVehicleMappingRepository zoneVehicleMappingRepository;
    
    @Autowired
    private VehicleRepository vehicleRepository;
    
    @Autowired
    private VehicleMappingRepository vehicleMappingRepository;

    @Value("${app.file.path.threshold-settings}")
    private String thresholdSettingsPath;

    private static final ObjectMapper objectMapper = new ObjectMapper();
    
    private static final Logger LOGGER = LoggerFactory.getLogger(SiteServiceImpl.class);

    @Transactional
    @Override
    public Mono<ResponseEntity<Response>> saveSiteData(FilePart filePart, String customerId) {
        return filePart.content().collectList().flatMap(dataBuffers -> {
            String maxId = siteRepository.findMaxSiteId();
            AtomicInteger idCounter = new AtomicInteger((maxId != null) ? Integer.parseInt(maxId) : 0);
            try {
                byte[] bytes = new byte[dataBuffers.stream().mapToInt(b -> b.readableByteCount()).sum()];
                int offset = 0;
                for (DataBuffer buffer : dataBuffers) {
                    int len = buffer.readableByteCount();
                    buffer.read(bytes, offset, len);
                    offset += len;
                }
                String content = Files.readString(Paths.get(thresholdSettingsPath));
                JsonNode jsonContent = objectMapper.readTree(content);
                try (InputStream is = new ByteArrayInputStream(bytes);
                     Workbook workbook = new XSSFWorkbook(is)) {
                    Sheet sheet = workbook.getSheetAt(0);
                    for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                        Row row = sheet.getRow(i);
                        if (row == null) continue;
                        String siteIdStr = String.format("%04d", idCounter.incrementAndGet());
                        Site site = new Site();
                        site.setSiteId(siteIdStr);
                        site.setCustomerId(customerId);
                        site.setSiteName(getCellValue(row.getCell(3)));   
                        site.setSiteManager(getCellValue(row.getCell(4))); 
                        site.setSiteAddress(getCellValue(row.getCell(5))); 
                        site.setSiteLat(getCellValue(row.getCell(6)));    
                        site.setSiteLong(getCellValue(row.getCell(7)));   
                        site.setSiteCreatedOn(new Timestamp(System.currentTimeMillis()));
                        siteRepository.save(site);
                        Menu menu = new Menu();
                        menu.setSiteId(siteIdStr);
                        menu.setCustomerId(customerId);
                        menu.setLiveGridView(parseSafeInt(getCellValue(row.getCell(8))));     
                        menu.setFleetProductivity(parseSafeInt(getCellValue(row.getCell(9)))); 
                        menu.setUptimeUtilization(parseSafeInt(getCellValue(row.getCell(10))));
                        menu.setLive_map(parseSafeInt(getCellValue(row.getCell(11))));  
                        menu.setModuleTransitionTime(parseSafeInt(getCellValue(row.getCell(12)))); 
                        menu.setTransitionEnable(parseSafeInt(getCellValue(row.getCell(13)))); 
                        menu.setCreatedBy(getCellValue(row.getCell(1)));                     
                        menu.setCreatedOn(new Timestamp(System.currentTimeMillis()));
                        menuRepository.save(menu);
                        Admin admin = new Admin();
                        admin.setSiteId(siteIdStr);
                        admin.setCustomerId(customerId);
                        admin.setTargetThresholdSettings(jsonContent);
                        String profileStr = getCellValue(row.getCell(2));
                        admin.setProfileSettings(parseSafeJson(profileStr));
                        admin.setCreatedBy(getCellValue(row.getCell(1)));
                        admin.setCreatedOn(new Timestamp(System.currentTimeMillis()));
                        adminRepository.save(admin);
                    }
                }
                return Mono.just(ResponseBuilder.buildResponse(HttpStatus.OK, "Saved Successfully from Excel", 200, true));
            } catch (Exception e) {
                e.printStackTrace();
                return Mono.just(ResponseBuilder.buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Processing failed: " + e.getMessage(), 500, false));
            }
        }).flatMap(mono -> mono);
    }

    private String getCellValue(Cell cell) {
        if (cell == null) return "";
        switch (cell.getCellType()) {
            case STRING: return cell.getStringCellValue();
            case NUMERIC: 
                return String.valueOf((long) cell.getNumericCellValue());
            case BOOLEAN: return String.valueOf(cell.getBooleanCellValue());
            default: return "";
        }
    }

    private Integer parseSafeInt(String value) {
        try {
            return (value == null || value.trim().isEmpty()) ? 0 : Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private JsonNode parseSafeJson(String jsonString) {
        try {
            if (jsonString == null || jsonString.trim().isEmpty()) {
                return objectMapper.createObjectNode();
            }
            return objectMapper.readTree(jsonString);
        } catch (Exception e) {
            return objectMapper.createObjectNode();
        }
    }

	@Override
	public Mono<ResponseEntity<Response>> saveSubSiteData(InputRequest inputRequest) {
		MetaDataDetails metaData = inputRequest.getMetaDataDetails();
		List<RequestData> dataList = inputRequest.getRequestDataList();
		String maxId = subSiteRepository.findMaxSiteId();
        AtomicInteger idCounter = new AtomicInteger((maxId != null) ? Integer.parseInt(maxId) : 0);
        try {
        dataList.stream().forEach(requestData -> {
            String subsiteIdStr = String.format("%04d", idCounter.incrementAndGet());
        SubSite subSite = new SubSite();
		subSite.setApplication(requestData.getApplication());
		subSite.setCreatedBy(requestData.getCreatedBy());
		subSite.setCreatedOn(new Timestamp(System.currentTimeMillis()));
		subSite.setOtherDetail(requestData.getOtherDetail());
		subSite.setSiteId(requestData.getSiteId());
		subSite.setSubsiteName(requestData.getSubsiteName());
		subSite.setSubsiteId(subsiteIdStr);
		subSiteRepository.save(subSite);
	});
        return ResponseBuilder.buildResponse(HttpStatus.OK, "Successfully created Sub Site", 200, true);
        }
        catch (Exception e) {
            e.printStackTrace();
            return ResponseBuilder.buildResponse(HttpStatus.INTERNAL_SERVER_ERROR,"Sub-site could not be created. Please try again...", 500, false);
}
}

	@Override
	public Mono<ResponseEntity<Response>> editSubSiteData(InputRequest inputRequest) {
		MetaDataDetails metaData = inputRequest.getMetaDataDetails();
		RequestData requestData = inputRequest.getRequestData();
		if (requestData.getSubsiteId() != null && requestData.getSiteId() != null) {
	        return Mono.justOrEmpty(subSiteRepository.findBySiteIdAndSubsiteId(requestData.getSiteId(), requestData.getSubsiteId()))
	            .flatMap(subsite -> {
	                if (requestData.getSubsiteName() != null) {
	                    subsite.setSubsiteName(requestData.getSubsiteName());
	                }
	                if (requestData.getApplication() != null) {
	                    subsite.setApplication(requestData.getApplication());
	                }
	                if (requestData.getOtherDetail() != null) {
	                    subsite.setOtherDetail(requestData.getOtherDetail());
	                }
	                if (requestData.getUpdatedBy() != null) {
	                    subsite.setUpdatedBy(requestData.getUpdatedBy());
	                }
	                subsite.setUpdatedOn(new Timestamp(System.currentTimeMillis()));
	                subSiteRepository.save(subsite);
	                return ResponseBuilder.buildResponse(HttpStatus.OK, "Updated Successfully", 200, true);
	            })
	            .switchIfEmpty(ResponseBuilder.buildResponse(HttpStatus.NOT_FOUND, "Subsite not found", 404, false));
	    } else {
	        return ResponseBuilder.buildResponse(HttpStatus.BAD_REQUEST, "Enter valid subsiteId and siteId", 202, false);
	    }
}

//	@Override
//	public Mono<ResponseEntity<Response>> mapVehicleSubSite(InputRequest inputRequest) {
//		MetaDataDetails metaData = inputRequest.getMetaDataDetails();
//		RequestData requestData = inputRequest.getRequestData();
//		String regNo= Optional.ofNullable(requestData.getRegistrationNo()).orElse(null);
//		String modelNo= Optional.ofNullable(requestData.getModelNo()).orElse(null);
//		String brandName= Optional.ofNullable(requestData.getBrandName()).orElse(null);
//		String fuelType= Optional.ofNullable(requestData.getFuelType()).orElse(null);
//		return vehicleRepository.getVehicles(regNo, modelNo, brandName, fuelType)
//			    .collectList()
//			    .flatMap(vehicles -> {
//			        if (vehicles.isEmpty()) {
//			            return ResponseBuilder.buildResponse(HttpStatus.NOT_FOUND, "Vehicle not found", 404, false);
//			        }
//			        vehicles.forEach(vehicle -> {
//			            VehicleMapping mapper = new VehicleMapping();
//			            mapper.setRowId(vehicle.getRowId());
//			            mapper.setChassisNo(vehicle.getChassisNo());
//			            mapper.setSubsiteId(requestData.getSubsiteId());
//			            mapper.setCreatedBy(metaData.getCustomerId());
//			            mapper.setCreatedOn(new Timestamp(System.currentTimeMillis()));
//			            vehicleMappingRepository.save(mapper);
//			        });
//			        return ResponseBuilder.buildResponse(HttpStatus.OK, "Successfully assigned", 200, true);
//			    });
//	}

	@Override
	public Mono<List<SubSite>> fetchSubSiteDetails(InputRequest inputRequest) {
		MetaDataDetails metaData = inputRequest.getMetaDataDetails();
		RequestData requestData = inputRequest.getRequestData();
		return Mono.just(subSiteRepository.findAll());
		
	}

	@Override
	public Mono<ResponseEntity<Response>> assignZones(InputRequest inputRequest) {
	    MetaDataDetails metaData = inputRequest.getMetaDataDetails();
	    RequestData requestData = inputRequest.getRequestData();
	    if (requestData.getZoneId() == null) {
	        return ResponseBuilder.buildResponse(HttpStatus.BAD_REQUEST, "Zone ID is required", 400, false);
	    }
	    return Mono.fromCallable(() -> {
	        ZoneVehicleMapping mapping = new ZoneVehicleMapping();
	        mapping.setRowId(requestData.getRowId());
	        mapping.setChassisNo(requestData.getChassisNo());
	        mapping.setZoneId(requestData.getZoneId());
	        mapping.setCreatedOn(new Timestamp(System.currentTimeMillis()));
	        mapping.setCreatedBy(metaData.getCustomerId());
	        return zoneVehicleMappingRepository.save(mapping);
	    })
	    .flatMap(savedMapping -> 
	        ResponseBuilder.buildResponse(HttpStatus.OK, "Successfully assigned ZoneId", 200, true)
	    )
	    .onErrorResume(e -> {
	            return ResponseBuilder.buildResponse(HttpStatus.BAD_REQUEST," This Zone does not exist", 400, false);
	        });
	    }
	

	@Override
	public Mono<ResponseEntity<Response>> updateSiteData(InputRequest inputRequest) {
	    MetaDataDetails metaData = inputRequest.getMetaDataDetails();
	    RequestData requestData = inputRequest.getRequestData();
	    if (requestData.getSiteId() == null) {
	        return ResponseBuilder.buildResponse(HttpStatus.BAD_REQUEST, "siteId is required", 400, false);
	    }
	    return Mono.justOrEmpty(siteRepository.findById(requestData.getSiteId()))
	        .flatMap(site -> {
	            if (requestData.getSiteName() != null) {
	                site.setSiteName(requestData.getSiteName());
	            }
	            if (requestData.getSiteAddress() != null) {
	                site.setSiteAddress(requestData.getSiteAddress());
	            }
	            if (requestData.getSiteManager() != null) {
	                site.setSiteManager(requestData.getSiteManager());
	            }
	            if (requestData.getSiteLat() != null) {
	                site.setSiteLat(requestData.getSiteLat());
	            }
	            if (requestData.getSiteLong() != null) {
	                site.setSiteLong(requestData.getSiteLong());
	            }
	            siteRepository.save(site);
	            return ResponseBuilder.buildResponse(HttpStatus.OK, "Successfully updated site", 200, true);
	        })
	        .switchIfEmpty(ResponseBuilder.buildResponse(HttpStatus.NOT_FOUND, "Enter valid siteId", 202, false));
	}

	@Override
	public Mono<ResponseEntity<Response>> deleteSiteData(InputRequest inputRequest) {
		RequestData requestData = inputRequest.getRequestData();
	    if (requestData.getSiteId() == null) {
	        return ResponseBuilder.buildResponse(HttpStatus.BAD_REQUEST, "siteId is required", 400, false);
	    }
	    return Mono.justOrEmpty(siteRepository.findById(requestData.getSiteId()))
		        .flatMap(site -> {
		        	 menuRepository.deleteBySiteId(site.getSiteId());
                     adminRepository.deleteBySiteId(site.getSiteId());
		        	 subSiteRepository.deleteBySiteId(site.getSiteId());
		        	 siteRepository.deleteById(site.getSiteId());
		            return ResponseBuilder.buildResponse(HttpStatus.OK, "Successfully deleted site", 200, true);
		        })
		        .switchIfEmpty(ResponseBuilder.buildResponse(HttpStatus.NOT_FOUND, "Enter valid siteId", 202, false));
	}

	@Override
	public Mono<ResponseEntity<Response>> deleteSubSiteData(InputRequest inputRequest) {
		RequestData requestData = inputRequest.getRequestData();
	    if (requestData.getSubsiteId() == null) {
	        return ResponseBuilder.buildResponse(HttpStatus.BAD_REQUEST, "subsiteId is required", 400, false);
	    }
	    return Mono.justOrEmpty(subSiteRepository.findById(requestData.getSubsiteId()))
		        .flatMap(site -> {
		        	 subSiteRepository.deleteBySiteId(site.getSubsiteId());
		            return ResponseBuilder.buildResponse(HttpStatus.OK, "Successfully deleted subsite", 200, true);
		        })
		        .switchIfEmpty(ResponseBuilder.buildResponse(HttpStatus.NOT_FOUND, "Enter valid subsiteId", 202, false));
	}

	@Override
	public Mono<ResponseEntity<Response>> createZones(InputRequest inputRequest) {
	    MetaDataDetails metaData = inputRequest.getMetaDataDetails();
	    RequestData requestData = inputRequest.getRequestData();
	    Zone zone=new Zone();
	    try {
		if(requestData.getZoneId()!=null) {
			zone.setZoneId(requestData.getZoneId());
		}
		if(requestData.getSiteId()!=null) {
			zone.setSiteId(requestData.getSiteId());
		}
		if(requestData.getZoneName()!=null)
		{
			zone.setZoneName(requestData.getZoneName());
		}
		if(requestData.getCreatedBy()!=null)
		{
			zone.setCreatedBy(requestData.getCreatedBy());
		}
		zone.setCreatedOn(new Timestamp(System.currentTimeMillis()));
		zoneRepository.save(zone);
		return ResponseBuilder.buildResponse(HttpStatus.OK, "Successfully deleted subsite", 200, true);
	}
	catch(Exception e) {
        return ResponseBuilder.buildResponse(HttpStatus.INTERNAL_SERVER_ERROR,"Zone cannot be created", 500, false);
	}
}

	@Override
	public Mono<ResponseEntity<Response>> updateZones(InputRequest inputRequest) {
		MetaDataDetails metaData = inputRequest.getMetaDataDetails();
	    RequestData requestData = inputRequest.getRequestData();
	    if (requestData.getZoneId() == null) {
	        return ResponseBuilder.buildResponse(HttpStatus.BAD_REQUEST, "zoneId is required", 400, false);
	    }
	    return Mono.justOrEmpty(zoneRepository.findById(requestData.getZoneId()))
	        .flatMap(zone -> {
	            if (requestData.getZoneName() != null) {
	            	zone.setZoneName(requestData.getZoneName());
	            }
	            if (requestData.getSiteId() != null) {
	            	zone.setSiteId(requestData.getSiteId());
	            }
	            if(requestData.getUpdatedBy()!=null) {
	            	zone.setUpdatedBy(requestData.getUpdatedBy());
	            }
	            zone.setUpdatedOn(new Timestamp(System.currentTimeMillis()));
	            zoneRepository.save(zone);
	            return ResponseBuilder.buildResponse(HttpStatus.OK, "Successfully updated zone", 200, true);
	        })
	        .switchIfEmpty(ResponseBuilder.buildResponse(HttpStatus.NOT_FOUND, "Enter valid zoneId", 202, false));
}

//	@Override
//	public Mono<ResponseEntity<Response>> displaySubsiteCards(InputRequest inputRequest) {
//		MetaDataDetails metaData = inputRequest.getMetaDataDetails();
//	    RequestData requestData = inputRequest.getRequestData();
//	    
//	    String subsiteName=Optional.ofNullable(requestData.getSubsiteName()).orElse(null);
//	    String zoneName=Optional.ofNullable(requestData.getZoneName()).orElse(null);
//	    Timestamp createdOn=Optional.ofNullable(requestData.getCreatedOn()).orElse(null);
//	    String createdBy=Optional.ofNullable(requestData.getCreatedBy()).orElse(null);
//
//	    Mono<List<HelperDTO>> subsites= subSiteRepository.fetchSubsites(subsiteName,zoneName,createdOn,createdBy).collectList();
//	    Mono<Long> vehicleCount= subSiteRepository.fetchVehicleCount(subsiteName,zoneName,createdOn,createdBy);
//	    
//	    return Mono.zip(subsites,vehicleCount).flatMap(tuple ->{
//	    	List<HelperDTO> subsiteCards=tuple.getT1();
//	    	Long totalCount=tuple.getT2();
//	    	if(subsiteCards!=null) {
//	    	ResponseObject responseObject=new ResponseObject();
//	    	responseObject.setSubsiteCards(subsiteCards);
//	    	responseObject.setTotalCount(totalCount);
//	    	return ResponseBuilder.buildResponseSuccess(HttpStatus.OK, "Success", 200, true, responseObject);
//	    	}
//	    	else
//	    		return ResponseBuilder.buildResponse(HttpStatus.NOT_FOUND, "Invalid input", 202, false);
//	    });
//	}
	
	@Transactional
	public void processExcelUpdates(String filePath) {
	    try {
	        String maxId = siteRepository.findMaxSiteId();
	        AtomicInteger idCounter = new AtomicInteger((maxId != null) ? Integer.parseInt(maxId) : 0);
	        try (InputStream is = new FileInputStream(new File(filePath));
	             Workbook workbook = new XSSFWorkbook(is)) {
	            Sheet sheet = workbook.getSheetAt(0);
	            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
	                Row row = sheet.getRow(i);
	                if (row == null) continue;
	                String siteIdStr = String.format("%04d", idCounter.incrementAndGet());
	                Site site = new Site();
	                site.setSiteId(siteIdStr);
	                site.setCustomerId(getCellValue(row.getCell(0)));
	                site.setSiteName(getCellValue(row.getCell(1)));   
	                site.setSiteManager(getCellValue(row.getCell(2))); 
	                site.setSiteAddress(getCellValue(row.getCell(3))); 
	                site.setSiteLat(getCellValue(row.getCell(4)));    
	                site.setSiteLong(getCellValue(row.getCell(5)));   
	                site.setSiteCreatedOn(new Timestamp(System.currentTimeMillis()));
	                siteRepository.save(site);
	            }
	        }
	    } catch (Exception e) {
	        LOGGER.error("Scheduled update failed ", e);
	    }
	}
}