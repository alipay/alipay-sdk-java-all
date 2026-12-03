package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.msaas.mediarecog.aivisionstored.order.create response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-23 19:57:58
 */
public class AlipayMsaasMediarecogAivisionstoredOrderCreateResponse extends AlipayResponse {

	private static final long serialVersionUID = 1694218152268714125L;

	/** 
	 * 生成全局唯一的订单id
	 */
	@ApiField("order_id")
	private String orderId;

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public String getOrderId( ) {
		return this.orderId;
	}

}
