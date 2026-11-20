package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.isv.inquiryorder.create response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-04 14:13:18
 */
public class AlipayCommerceMedicalIsvInquiryorderCreateResponse extends AlipayResponse {

	private static final long serialVersionUID = 3314476825915224674L;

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
