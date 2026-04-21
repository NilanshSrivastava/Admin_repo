package com.sampark.admin.scheduling;

import java.io.File;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import com.sampark.admin.repository.SiteRepository;
import com.sampark.admin.service.SiteService;

@Component
public class Scheduler {
	
	@Autowired
	SiteRepository siteRepository;
	
	@Autowired
	WebClient webClient;
	
	@Autowired
	SiteService siteService;
	
	private static final Logger LOGGER = LoggerFactory.getLogger(Scheduler.class);
	
	@Scheduled(cron = "0 30 11 * * *")
    public void runSiteUpdates() {
        String pendingFilePath = "D:/JsonPayload/JsonValues.txt.xlsx";
        File file = new File(pendingFilePath);
        if (file.exists()) {
            LOGGER.info("File found! Starting process...");
            siteService.processExcelUpdates(pendingFilePath);
        } else {
            LOGGER.warn("File NOT found at the specified path.");
        }
	}
}
