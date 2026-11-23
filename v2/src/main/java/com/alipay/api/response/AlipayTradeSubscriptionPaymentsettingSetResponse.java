package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.trade.subscription.paymentsetting.set response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-17 18:13:02
 */
public class AlipayTradeSubscriptionPaymentsettingSetResponse extends AlipayResponse {

	private static final long serialVersionUID = 7652688456297634335L;

	/** 
	 * 订阅ID
	 */
	@ApiField("subscription_id")
	private String subscriptionId;

	public void setSubscriptionId(String subscriptionId) {
		this.subscriptionId = subscriptionId;
	}
	public String getSubscriptionId( ) {
		return this.subscriptionId;
	}

}
