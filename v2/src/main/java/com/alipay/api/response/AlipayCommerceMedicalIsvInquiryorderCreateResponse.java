package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.isv.inquiryorder.create response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-20 22:42:54
 */
public class AlipayCommerceMedicalIsvInquiryorderCreateResponse extends AlipayResponse {

	private static final long serialVersionUID = 3789755892885167917L;

	/** 
	 * 阿福互医订单号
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
