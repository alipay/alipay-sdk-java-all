package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.offlinelabor.insurance.sign response.
 * 
 * @author auto create
 * @since 1.0, 2026-10-29 10:20:11
 */
public class AlipayCommerceOfflinelaborInsuranceSignResponse extends AlipayResponse {

	private static final long serialVersionUID = 6455182248452827874L;

	/** 
	 * 企业支付宝签约页面链接
	 */
	@ApiField("sign_page_url")
	private String signPageUrl;

	public void setSignPageUrl(String signPageUrl) {
		this.signPageUrl = signPageUrl;
	}
	public String getSignPageUrl( ) {
		return this.signPageUrl;
	}

}
