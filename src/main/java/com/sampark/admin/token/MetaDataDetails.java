package com.sampark.admin.token;

import java.io.Serial;
import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class MetaDataDetails implements Serializable {

    @Serial
	private static final long serialVersionUID = 1L;
	private String customerId;
	private String personId;
	private String roleName;
	private String mobileNo;
	private String email;
	private String deviceId;
	private String roleId;
	private String roleType;
}