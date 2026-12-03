package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.security.aipay.apass.submit response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-03 19:42:56
 */
public class AlipaySecurityAipayApassSubmitResponse extends AlipayResponse {

	private static final long serialVersionUID = 7463266934478538218L;

	/** 
	 * agent注册的身份token，若为空则说明设备注册失败
	 */
	@ApiField("agent_token")
	private String agentToken;

	/** 
	 * 设备注册的身份token，若为空则说明设备注册失败
	 */
	@ApiField("device_token")
	private String deviceToken;

	public void setAgentToken(String agentToken) {
		this.agentToken = agentToken;
	}
	public String getAgentToken( ) {
		return this.agentToken;
	}

	public void setDeviceToken(String deviceToken) {
		this.deviceToken = deviceToken;
	}
	public String getDeviceToken( ) {
		return this.deviceToken;
	}

}
