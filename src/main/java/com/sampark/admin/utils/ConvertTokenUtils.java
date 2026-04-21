package com.sampark.admin.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sampark.admin.token.MetaDataDetails;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class ConvertTokenUtils {

    private static final Logger LOGGER = LoggerFactory.getLogger(ConvertTokenUtils.class);

	private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

	public MetaDataDetails convertTokenToObject(String jsonString) {
		try {
			return OBJECT_MAPPER.readValue(jsonString, MetaDataDetails.class);
		} catch (Exception e) {
            LOGGER.error("exception in convertTokenToObject: {}", e.getMessage());
		}
		return null;
	}

   
}
