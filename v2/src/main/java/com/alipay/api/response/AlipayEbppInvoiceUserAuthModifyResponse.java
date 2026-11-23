package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.ebpp.invoice.user.auth.modify response.
 * 
 * @author auto create
 * @since 1.0, 2026-10-29 14:03:00
 */
public class AlipayEbppInvoiceUserAuthModifyResponse extends AlipayResponse {

	private static final long serialVersionUID = 2386991724394528529L;

	/** 
	 * 用户签约协议链接，成功时返回，失败时不返回
	 */
	@ApiField("protocol_url")
	private String protocolUrl;

	public void setProtocolUrl(String protocolUrl) {
		this.protocolUrl = protocolUrl;
	}
	public String getProtocolUrl( ) {
		return this.protocolUrl;
	}

}
