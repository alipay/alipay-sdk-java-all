package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 摄像头云端token
 *
 * @author auto create
 * @since 1.0, 2026-11-23 19:57:58
 */
public class AIRetailCameraToken extends AlipayObject {

	private static final long serialVersionUID = 6691678575978758192L;

	/**
	 * 萤石摄像头云端访问token信息
	 */
	@ApiField("ezviz")
	private AIRetailCameraTokenEzviz ezviz;

	/**
	 * tplink云端访问token
	 */
	@ApiField("tplink")
	private AIRetailCameraTokenTplink tplink;

	public AIRetailCameraTokenEzviz getEzviz() {
		return this.ezviz;
	}
	public void setEzviz(AIRetailCameraTokenEzviz ezviz) {
		this.ezviz = ezviz;
	}

	public AIRetailCameraTokenTplink getTplink() {
		return this.tplink;
	}
	public void setTplink(AIRetailCameraTokenTplink tplink) {
		this.tplink = tplink;
	}

}
