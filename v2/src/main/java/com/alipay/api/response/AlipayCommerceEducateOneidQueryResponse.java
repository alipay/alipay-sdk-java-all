package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.educate.oneid.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-09 13:38:02
 */
public class AlipayCommerceEducateOneidQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 2216562573568449988L;

	/** 
	 * AUTHORIZED 为已同意，DENIED 为明确拒绝，null 为尚未选择
	 */
	@ApiField("auth_status")
	private String authStatus;

	/** 
	 * 按照指定信息加密后的值
	 */
	@ApiField("one_id")
	private String oneId;

	public void setAuthStatus(String authStatus) {
		this.authStatus = authStatus;
	}
	public String getAuthStatus( ) {
		return this.authStatus;
	}

	public void setOneId(String oneId) {
		this.oneId = oneId;
	}
	public String getOneId( ) {
		return this.oneId;
	}

}
