package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.hdfhealthteam.getvediojumpurl.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-30 17:48:03
 */
public class AlipayCommerceMedicalHdfhealthteamGetvediojumpurlQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 6444949853523998834L;

	/** 
	 * 成功时返回跳转链接
	 */
	@ApiField("jump_url")
	private String jumpUrl;

	public void setJumpUrl(String jumpUrl) {
		this.jumpUrl = jumpUrl;
	}
	public String getJumpUrl( ) {
		return this.jumpUrl;
	}

}
