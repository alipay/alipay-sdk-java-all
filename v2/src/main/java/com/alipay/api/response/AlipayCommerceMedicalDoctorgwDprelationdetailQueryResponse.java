package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.doctorgw.dprelationdetail.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-14 09:53:04
 */
public class AlipayCommerceMedicalDoctorgwDprelationdetailQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 2185764421554512634L;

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
