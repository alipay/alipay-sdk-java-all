package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.ebpp.ebpp.transfer.shakecode.create response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-30 11:48:02
 */
public class AlipayEbppEbppTransferShakecodeCreateResponse extends AlipayResponse {

	private static final long serialVersionUID = 1365232671197462992L;

	/** 
	 * 吱口令
	 */
	@ApiField("shake_code")
	private String shakeCode;

	public void setShakeCode(String shakeCode) {
		this.shakeCode = shakeCode;
	}
	public String getShakeCode( ) {
		return this.shakeCode;
	}

}
