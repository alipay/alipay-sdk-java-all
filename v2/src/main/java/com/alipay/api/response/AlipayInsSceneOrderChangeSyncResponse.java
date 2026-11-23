package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.ins.scene.order.change.sync response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-18 11:13:03
 */
public class AlipayInsSceneOrderChangeSyncResponse extends AlipayResponse {

	private static final long serialVersionUID = 7659833851956526164L;

	/** 
	 * 受理单号
	 */
	@ApiField("accept_order_id")
	private String acceptOrderId;

	public void setAcceptOrderId(String acceptOrderId) {
		this.acceptOrderId = acceptOrderId;
	}
	public String getAcceptOrderId( ) {
		return this.acceptOrderId;
	}

}
