package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.im.info.sync response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-18 14:53:04
 */
public class AlipayCommerceMedicalImInfoSyncResponse extends AlipayResponse {

	private static final long serialVersionUID = 3647933194126439918L;

	/** 
	 * 结果数据
true，false
	 */
	@ApiField("result")
	private Boolean result;

	public void setResult(Boolean result) {
		this.result = result;
	}
	public Boolean getResult( ) {
		return this.result;
	}

}
