package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.career.jobinterview.auth response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-16 12:58:01
 */
public class AlipayCommerceCareerJobinterviewAuthResponse extends AlipayResponse {

	private static final long serialVersionUID = 4352662676681245278L;

	/** 
	 * 面试报告访问凭证
	 */
	@ApiField("ctoken")
	private String ctoken;

	/** 
	 * 凭证到期时间
	 */
	@ApiField("expire_time")
	private String expireTime;

	public void setCtoken(String ctoken) {
		this.ctoken = ctoken;
	}
	public String getCtoken( ) {
		return this.ctoken;
	}

	public void setExpireTime(String expireTime) {
		this.expireTime = expireTime;
	}
	public String getExpireTime( ) {
		return this.expireTime;
	}

}
