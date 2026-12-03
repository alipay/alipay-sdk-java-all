package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.career.jobinterview.notify response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-16 13:02:56
 */
public class AlipayCommerceCareerJobinterviewNotifyResponse extends AlipayResponse {

	private static final long serialVersionUID = 3443925789835296287L;

	/** 
	 * 本次受理结果对应的平台面试订单号。
	 */
	@ApiField("order_no")
	private String orderNo;

	/** 
	 * 原样返回本次请求中的商户业务流水号。
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}
	public String getOrderNo( ) {
		return this.orderNo;
	}

	public void setOutBizNo(String outBizNo) {
		this.outBizNo = outBizNo;
	}
	public String getOutBizNo( ) {
		return this.outBizNo;
	}

}
