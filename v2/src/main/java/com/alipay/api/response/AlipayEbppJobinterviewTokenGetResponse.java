package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.ebpp.jobinterview.token.get response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-06 21:47:59
 */
public class AlipayEbppJobinterviewTokenGetResponse extends AlipayResponse {

	private static final long serialVersionUID = 8499635189691392932L;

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
