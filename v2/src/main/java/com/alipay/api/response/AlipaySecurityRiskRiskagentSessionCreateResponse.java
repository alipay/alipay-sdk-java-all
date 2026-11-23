package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.security.risk.riskagent.session.create response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-04 17:08:00
 */
public class AlipaySecurityRiskRiskagentSessionCreateResponse extends AlipayResponse {

	private static final long serialVersionUID = 3298193621921995126L;

	/** 
	 * 灵矍 store.id,作 session_id;仅 result_code=SUCCESS 时返回,商户保留用于 query 接口
	 */
	@ApiField("session_id")
	private String sessionId;

	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}
	public String getSessionId( ) {
		return this.sessionId;
	}

}
