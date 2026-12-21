package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.ec.paycode.urlsharecode.generate response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-16 15:18:04
 */
public class AlipayCommerceEcPaycodeUrlsharecodeGenerateResponse extends AlipayResponse {

	private static final long serialVersionUID = 1287339422419731796L;

	/** 
	 * 付款码跳转链接
	 */
	@ApiField("pay_code_url")
	private String payCodeUrl;

	/** 
	 * 吱口令。当入参create_share_code=true时返回
	 */
	@ApiField("share_code")
	private String shareCode;

	public void setPayCodeUrl(String payCodeUrl) {
		this.payCodeUrl = payCodeUrl;
	}
	public String getPayCodeUrl( ) {
		return this.payCodeUrl;
	}

	public void setShareCode(String shareCode) {
		this.shareCode = shareCode;
	}
	public String getShareCode( ) {
		return this.shareCode;
	}

}
