package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.aipay.widget.consult response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-02 11:38:04
 */
public class AlipayAipayWidgetConsultResponse extends AlipayResponse {

	private static final long serialVersionUID = 4676381866447487616L;

	/** 
	 * 业务数据
	 */
	@ApiField("business_data")
	private String businessData;

	public void setBusinessData(String businessData) {
		this.businessData = businessData;
	}
	public String getBusinessData( ) {
		return this.businessData;
	}

}
