package com.sampark.admin.entity;


import java.io.Serial;
import java.io.Serializable;
import java.util.List;

import com.sampark.admin.token.MetaDataDetails;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InputRequest implements Serializable {

    @Serial
	private static final long serialVersionUID = 1L;

	private String requestId;

	Request request;
	RequestData requestData;
	MetaDataDetails metaDataDetails;
	List<RequestData> requestDataList;
}
