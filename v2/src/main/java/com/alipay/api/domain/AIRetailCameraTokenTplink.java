package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 云值守摄像头云端拉流token
 *
 * @author auto create
 * @since 1.0, 2026-11-23 19:52:08
 */
public class AIRetailCameraTokenTplink extends AlipayObject {

	private static final long serialVersionUID = 2372843222147951219L;

	/**
	 * tplink的ak信息
	 */
	@ApiField("ak")
	private String ak;

	/**
	 * 令牌过期时间
	 */
	@ApiField("expire_time")
	private Long expireTime;

	/**
	 * tplink的sk信息
	 */
	@ApiField("sk")
	private String sk;

	public String getAk() {
		return this.ak;
	}
	public void setAk(String ak) {
		this.ak = ak;
	}

	public Long getExpireTime() {
		return this.expireTime;
	}
	public void setExpireTime(Long expireTime) {
		this.expireTime = expireTime;
	}

	public String getSk() {
		return this.sk;
	}
	public void setSk(String sk) {
		this.sk = sk;
	}

}
