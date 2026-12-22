package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: datadigital.aics.dtresource.openapiall.transfer response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-10 14:43:03
 */
public class DatadigitalAicsDtresourceOpenapiallTransferResponse extends AlipayResponse {

	private static final long serialVersionUID = 6199838754439796695L;

	/** 
	 * 业务数据
	 */
	@ApiField("biz_data")
	private String bizData;

	public void setBizData(String bizData) {
		this.bizData = bizData;
	}
	public String getBizData( ) {
		return this.bizData;
	}

}
