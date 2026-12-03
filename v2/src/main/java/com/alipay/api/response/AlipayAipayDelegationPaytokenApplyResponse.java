package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.aipay.delegation.paytoken.apply response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-17 19:41:25
 */
public class AlipayAipayDelegationPaytokenApplyResponse extends AlipayResponse {

	private static final long serialVersionUID = 5795717322656791253L;

	/** 
	 * 委托支付token，用于推进支付
	 */
	@ApiField("pay_token")
	private String payToken;

	/** 
	 * 有效截止时间
	 */
	@ApiField("valid_end_time")
	private String validEndTime;

	public void setPayToken(String payToken) {
		this.payToken = payToken;
	}
	public String getPayToken( ) {
		return this.payToken;
	}

	public void setValidEndTime(String validEndTime) {
		this.validEndTime = validEndTime;
	}
	public String getValidEndTime( ) {
		return this.validEndTime;
	}

}
