package com.sampark.admin.dto;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
@JsonInclude(value = Include.NON_NULL)
public class Response {

	private boolean status;
	
	private int statusCode;
	
	private String message;
	
	private ResponseObject responseObject;
	
	private Object data;
	private Object pageData;
}