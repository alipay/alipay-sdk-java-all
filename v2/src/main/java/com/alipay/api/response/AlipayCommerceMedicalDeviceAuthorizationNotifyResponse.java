package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.device.authorization.notify response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-09 15:37:59
 */
public class AlipayCommerceMedicalDeviceAuthorizationNotifyResponse extends AlipayResponse {

	private static final long serialVersionUID = 7786831634171124958L;

	/** 
	 * 平台生成的绑定关系标识；授权成功返回，重复处理返回同值，取消授权返回所处理关系的标识。
	 */
	@ApiField("bind_id")
	private String bindId;

	public void setBindId(String bindId) {
		this.bindId = bindId;
	}
	public String getBindId( ) {
		return this.bindId;
	}

}
