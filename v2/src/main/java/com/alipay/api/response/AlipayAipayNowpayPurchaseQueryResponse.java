package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.aipay.nowpay.purchase.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-09 10:27:58
 */
public class AlipayAipayNowpayPurchaseQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 8412546417583872585L;

	/** 
	 * 购买结果
	 */
	@ApiField("purchase_status")
	private String purchaseStatus;

	/** 
	 * 支付宝订单号
	 */
	@ApiField("trade_no")
	private String tradeNo;

	public void setPurchaseStatus(String purchaseStatus) {
		this.purchaseStatus = purchaseStatus;
	}
	public String getPurchaseStatus( ) {
		return this.purchaseStatus;
	}

	public void setTradeNo(String tradeNo) {
		this.tradeNo = tradeNo;
	}
	public String getTradeNo( ) {
		return this.tradeNo;
	}

}
