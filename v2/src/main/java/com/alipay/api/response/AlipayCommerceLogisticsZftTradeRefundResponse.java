package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.logistics.zft.trade.refund response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-25 13:43:01
 */
public class AlipayCommerceLogisticsZftTradeRefundResponse extends AlipayResponse {

	private static final long serialVersionUID = 3823888246135387982L;

	/** 
	 * 退款交易对应的订单号
	 */
	@ApiField("order_no")
	private String orderNo;

	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}
	public String getOrderNo( ) {
		return this.orderNo;
	}

}
