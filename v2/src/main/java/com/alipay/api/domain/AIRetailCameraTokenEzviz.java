package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 云值守萤石摄像头云端拉流token
 *
 * @author auto create
 * @since 1.0, 2026-11-23 19:52:08
 */
public class AIRetailCameraTokenEzviz extends AlipayObject {

	private static final long serialVersionUID = 4897984918875695485L;

	/**
	 * 萤石摄像头token信息
	 */
	@ApiField("access_token")
	private String accessToken;

	/**
	 * 萤石平台的应用key
	 */
	@ApiField("app_key")
	private String appKey;

	public String getAccessToken() {
		return this.accessToken;
	}
	public void setAccessToken(String accessToken) {
		this.accessToken = accessToken;
	}

	public String getAppKey() {
		return this.appKey;
	}
	public void setAppKey(String appKey) {
		this.appKey = appKey;
	}

}
