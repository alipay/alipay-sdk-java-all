package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.open.sp.skill.create response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-20 13:42:55
 */
public class AlipayOpenSpSkillCreateResponse extends AlipayResponse {

	private static final long serialVersionUID = 4336648386162396311L;

	/** 
	 * 申请单号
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
