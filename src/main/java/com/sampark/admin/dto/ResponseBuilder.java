package com.sampark.admin.dto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;


import reactor.core.publisher.Mono;

public class ResponseBuilder {
	

	private ResponseBuilder() {}

	public static Mono<ResponseEntity<Response>> buildResponse(HttpStatus status, String message, int statusCode,
			boolean statusValue) {
		return Mono.just(ResponseEntity.status(status)
				.body(Response.builder().status(statusValue).message(message).statusCode(statusCode).build()));
	}

	public static Mono<ResponseEntity<Response>> buildResponseSuccess(HttpStatus status, String message, int statusCode,
			boolean statusValue, ResponseObject responseObject) {
		return Mono.just(ResponseEntity.status(status).body(Response.builder().status(statusValue).message(message)
				.statusCode(statusCode).responseObject(responseObject).build()));
	}

}
