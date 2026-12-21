package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: datadigital.aics.devin.voice.token.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-11 17:13:05
 */
public class DatadigitalAicsDevinVoiceTokenQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 5554472119193994858L;

	/** 
	 * webrtc token过期时间
	 */
	@ApiField("expires_at")
	private Long expiresAt;

	/** 
	 * webrtc token值
	 */
	@ApiField("webrtc_token")
	private String webrtcToken;

	public void setExpiresAt(Long expiresAt) {
		this.expiresAt = expiresAt;
	}
	public Long getExpiresAt( ) {
		return this.expiresAt;
	}

	public void setWebrtcToken(String webrtcToken) {
		this.webrtcToken = webrtcToken;
	}
	public String getWebrtcToken( ) {
		return this.webrtcToken;
	}

}
