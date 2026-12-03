package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.fund.wallet.order.close response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-01 00:07:43
 */
public class AlipayFundWalletOrderCloseResponse extends AlipayResponse {

	private static final long serialVersionUID = 4169366761518139911L;

	/** 
	 * 关单是否成功
	 */
	@ApiField("close_order")
	private Boolean closeOrder;

	/** 
	 * 订单id
	 */
	@ApiField("fund_order_id")
	private String fundOrderId;

	public void setCloseOrder(Boolean closeOrder) {
		this.closeOrder = closeOrder;
	}
	public Boolean getCloseOrder( ) {
		return this.closeOrder;
	}

	public void setFundOrderId(String fundOrderId) {
		this.fundOrderId = fundOrderId;
	}
	public String getFundOrderId( ) {
		return this.fundOrderId;
	}

}
