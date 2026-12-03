package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.meduser.crowd.match response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-27 14:58:01
 */
public class AlipayCommerceMedicalMeduserCrowdMatchResponse extends AlipayResponse {

	private static final long serialVersionUID = 7194567369776696377L;

	/** 
	 * 明细摘要
	 */
	@ApiField("detail")
	private String detail;

	/** 
	 * 是否应拦截
	 */
	@ApiField("hit")
	private Boolean hit;

	/** 
	 * 判定原因
	 */
	@ApiField("reason")
	private String reason;

	public void setDetail(String detail) {
		this.detail = detail;
	}
	public String getDetail( ) {
		return this.detail;
	}

	public void setHit(Boolean hit) {
		this.hit = hit;
	}
	public Boolean getHit( ) {
		return this.hit;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}
	public String getReason( ) {
		return this.reason;
	}

}
