package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.doctorgw.imfunction.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-14 09:58:06
 */
public class AlipayCommerceMedicalDoctorgwImfunctionQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 8125644659218974872L;

	/** 
	 * 返回值
	 */
	@ApiField("data")
	private String data;

	public void setData(String data) {
		this.data = data;
	}
	public String getData( ) {
		return this.data;
	}

}
