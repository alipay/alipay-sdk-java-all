package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: datadigital.aics.dtresource.openapiall.transfer response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-20 10:48:51
 */
public class DatadigitalAicsDtresourceOpenapiallTransferResponse extends AlipayResponse {

	private static final long serialVersionUID = 4229259988449894896L;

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
