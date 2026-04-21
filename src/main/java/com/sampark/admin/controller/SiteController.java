package com.sampark.admin.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import com.sampark.admin.dto.Response;
import com.sampark.admin.entity.InputRequest;
import com.sampark.admin.entity.RequestData;
import com.sampark.admin.entity.SubSite;
import com.sampark.admin.service.SiteService;
import com.sampark.admin.utils.ConvertTokenUtils;

import reactor.core.publisher.Mono;

@RequestMapping("/api")
@RestController
public class SiteController {
	
	@Autowired
	ConvertTokenUtils convertTokenUtils;
	@Autowired
	SiteService siteService;
	
	@PostMapping(value = "/save/site/master/data", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public Mono<ResponseEntity<Response>> saveSiteData(
	        @RequestPart("file") FilePart filePart,
	        @RequestHeader(value = "metaData", required = true) String tokenDetails) {
	    return Mono.just(tokenDetails)
	        .map(convertTokenUtils::convertTokenToObject)
	        .flatMap(metaDataDetails -> {
	            String customerId = metaDataDetails.getCustomerId();
	            return siteService.saveSiteData(filePart, customerId);
	        });
	}
	
	@PostMapping("/update/site/master/data")
	public Mono<ResponseEntity<Response>> updateSiteData(@RequestBody RequestData requestData,
			@RequestHeader(value = "metaData", required = true) String tokenDetails) {
		return Mono.just(tokenDetails).map(convertTokenUtils::convertTokenToObject).flatMap(metaDataDetails -> {
			InputRequest inputRequest = new InputRequest();
			inputRequest.setRequestData(requestData);
			inputRequest.setMetaDataDetails(metaDataDetails);
			return siteService.updateSiteData(inputRequest);
		});
	}
	
	@PostMapping("/delete/site/master/data")
	public Mono<ResponseEntity<Response>> deleteSiteData(@RequestBody RequestData requestData,
			@RequestHeader(value = "metaData", required = true) String tokenDetails) {
		return Mono.just(tokenDetails).map(convertTokenUtils::convertTokenToObject).flatMap(metaDataDetails -> {
			InputRequest inputRequest = new InputRequest();
			inputRequest.setRequestData(requestData);
			inputRequest.setMetaDataDetails(metaDataDetails);
			return siteService.deleteSiteData(inputRequest);
		});
	}
	
	@PostMapping("/save/subsite/data")
	public Mono<ResponseEntity<Response>> saveSubSiteData(@RequestBody List<RequestData> dataList,
			@RequestHeader(value = "metaData", required = true) String tokenDetails) {
		return Mono.just(tokenDetails).map(convertTokenUtils::convertTokenToObject).flatMap(metaDataDetails -> {
			InputRequest inputRequest = new InputRequest();
			inputRequest.setRequestDataList(dataList);
			inputRequest.setMetaDataDetails(metaDataDetails);
			return siteService.saveSubSiteData(inputRequest);
		});
	}
	
	@PostMapping("/edit/subsite/data")
	public Mono<ResponseEntity<Response>> editSubSiteData(@RequestBody RequestData requestData,
			@RequestHeader(value = "metaData", required = true) String tokenDetails) {
		return Mono.just(tokenDetails).map(convertTokenUtils::convertTokenToObject).flatMap(metaDataDetails -> {
			InputRequest inputRequest = new InputRequest();
			inputRequest.setRequestData(requestData);
			inputRequest.setMetaDataDetails(metaDataDetails);
			return siteService.editSubSiteData(inputRequest);
		});
	}
	
	@PostMapping("/delete/subsite/data")
	public Mono<ResponseEntity<Response>> deleteSubSiteData(@RequestBody RequestData requestData,
			@RequestHeader(value = "metaData", required = true) String tokenDetails) {
		return Mono.just(tokenDetails).map(convertTokenUtils::convertTokenToObject).flatMap(metaDataDetails -> {
			InputRequest inputRequest = new InputRequest();
			inputRequest.setRequestData(requestData);
			inputRequest.setMetaDataDetails(metaDataDetails);
			return siteService.deleteSubSiteData(inputRequest);
		});
	}
	
//	@PostMapping("/map/vehicle/on/subsite")
//	public Mono<ResponseEntity<Response>> mapVehicleSubSite(@RequestBody RequestData requestData,
//			@RequestHeader(value = "metaData", required = true) String tokenDetails) {
//		return Mono.just(tokenDetails).map(convertTokenUtils::convertTokenToObject).flatMap(metaDataDetails -> {
//			InputRequest inputRequest = new InputRequest();
//			inputRequest.setRequestData(requestData);
//			inputRequest.setMetaDataDetails(metaDataDetails);
//			return siteService.mapVehicleSubSite(inputRequest);
//		});
//	}
	
	@GetMapping("/fetch/subsite/details")
	public Mono<List<SubSite>> fetchSubSiteDetails(@RequestBody RequestData requestData,
			@RequestHeader(value = "metaData", required = true) String tokenDetails) {
		return Mono.just(tokenDetails).map(convertTokenUtils::convertTokenToObject).flatMap(metaDataDetails -> {
			InputRequest inputRequest = new InputRequest();
			inputRequest.setRequestData(requestData);
			inputRequest.setMetaDataDetails(metaDataDetails);
			return siteService.fetchSubSiteDetails(inputRequest);
		});
	}
	
	@PostMapping("/assign/zones")
	public Mono<ResponseEntity<Response>> assignZones(@RequestBody RequestData requestData,
			@RequestHeader(value = "metaData", required = true) String tokenDetails) {
		return Mono.just(tokenDetails).map(convertTokenUtils::convertTokenToObject).flatMap(metaDataDetails -> {
			InputRequest inputRequest = new InputRequest();
			inputRequest.setRequestData(requestData);
			inputRequest.setMetaDataDetails(metaDataDetails);
			return siteService.assignZones(inputRequest);
		});
	}
	
	@PostMapping("/create/zones")
	public Mono<ResponseEntity<Response>> createZones(@RequestBody RequestData requestData,
			@RequestHeader(value = "metaData", required = true) String tokenDetails) {
		return Mono.just(tokenDetails).map(convertTokenUtils::convertTokenToObject).flatMap(metaDataDetails -> {
			InputRequest inputRequest = new InputRequest();
			inputRequest.setRequestData(requestData);
			inputRequest.setMetaDataDetails(metaDataDetails);
			return siteService.createZones(inputRequest);
		});
	}
	
	@PostMapping("/update/zones")
	public Mono<ResponseEntity<Response>> updateZones(@RequestBody RequestData requestData,
			@RequestHeader(value = "metaData", required = true) String tokenDetails) {
		return Mono.just(tokenDetails).map(convertTokenUtils::convertTokenToObject).flatMap(metaDataDetails -> {
			InputRequest inputRequest = new InputRequest();
			inputRequest.setRequestData(requestData);
			inputRequest.setMetaDataDetails(metaDataDetails);
			return siteService.updateZones(inputRequest);
		});
	}
	
//	@PostMapping("/display/subsite/cards")
//	public Mono<ResponseEntity<Response>> displaySubsiteCards(@RequestBody RequestData requestData,
//			@RequestHeader(value = "metaData", required = true) String tokenDetails) {
//		return Mono.just(tokenDetails).map(convertTokenUtils::convertTokenToObject).flatMap(metaDataDetails -> {
//			InputRequest inputRequest = new InputRequest();
//			inputRequest.setRequestData(requestData);
//			inputRequest.setMetaDataDetails(metaDataDetails);
//			return siteService.displaySubsiteCards(inputRequest);
//		});
//	}
}
