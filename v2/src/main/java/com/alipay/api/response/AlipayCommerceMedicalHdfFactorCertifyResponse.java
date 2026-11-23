package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.hdf.factor.certify response.
 * 
 * @author auto create
 * @since 1.0, 2026-09-29 15:27:52
 */
public class AlipayCommerceMedicalHdfFactorCertifyResponse extends AlipayResponse {

	private static final long serialVersionUID = 3471845513584778884L;

	/** 
	 * 结果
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
