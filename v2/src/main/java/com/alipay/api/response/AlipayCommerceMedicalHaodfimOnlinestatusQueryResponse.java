package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.haodfim.onlinestatus.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-08 10:18:00
 */
public class AlipayCommerceMedicalHaodfimOnlinestatusQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 2511176651197619152L;

	/** 
	 * 活跃状态
	 */
	@ApiField("online")
	private Boolean online;

	public void setOnline(Boolean online) {
		this.online = online;
	}
	public Boolean getOnline( ) {
		return this.online;
	}

}
