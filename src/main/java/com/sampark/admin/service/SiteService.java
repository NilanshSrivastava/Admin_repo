package com.sampark.admin.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.http.codec.multipart.FilePart;
import com.sampark.admin.dto.Response;
import com.sampark.admin.entity.InputRequest;
import com.sampark.admin.entity.SubSite;

import reactor.core.publisher.Mono;

public interface SiteService {

	Mono<ResponseEntity<Response>> saveSiteData(FilePart filePart, String customerId);

	Mono<ResponseEntity<Response>> saveSubSiteData(InputRequest inputRequest);

	Mono<ResponseEntity<Response>> editSubSiteData(InputRequest inputRequest);

//	Mono<ResponseEntity<Response>> mapVehicleSubSite(InputRequest inputRequest);

	Mono<List<SubSite>> fetchSubSiteDetails(InputRequest inputRequest);

	Mono<ResponseEntity<Response>> assignZones(InputRequest inputRequest);

	Mono<ResponseEntity<Response>> updateSiteData(InputRequest inputRequest);

	Mono<ResponseEntity<Response>> deleteSiteData(InputRequest inputRequest);

	Mono<ResponseEntity<Response>> deleteSubSiteData(InputRequest inputRequest);

	Mono<ResponseEntity<Response>> createZones(InputRequest inputRequest);

	Mono<ResponseEntity<Response>> updateZones(InputRequest inputRequest);

	void processExcelUpdates(String pendingFilePath);

//	Mono<ResponseEntity<Response>> displaySubsiteCards(InputRequest inputRequest);

}
