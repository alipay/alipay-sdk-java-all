package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.JSON;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: grandsecurity.bizrisks.opinion.alarm.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-12 09:53:01
 */
public class GrandsecurityBizrisksOpinionAlarmQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 8738227859781767179L;

	/** 
	 * 返回参数
	 */
	@ApiField("data")
	private JSON data;

	public void setData(JSON data) {
		this.data = data;
	}
	public JSON getData( ) {
		return this.data;
	}

}
