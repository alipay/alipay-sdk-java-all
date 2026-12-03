package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 订阅支付设置配置
 *
 * @author auto create
 * @since 1.0, 2026-11-17 18:13:02
 */
public class AlipayTradeSubscriptionPaymentsettingSetModel extends AlipayObject {

	private static final long serialVersionUID = 2479883894233365449L;

	/**
	 * 付款人的customer_id
	 */
	@ApiField("payer_customer_id")
	private String payerCustomerId;

	/**
	 * 订阅ID
	 */
	@ApiField("subscription_id")
	private String subscriptionId;

	public String getPayerCustomerId() {
		return this.payerCustomerId;
	}
	public void setPayerCustomerId(String payerCustomerId) {
		this.payerCustomerId = payerCustomerId;
	}

	public String getSubscriptionId() {
		return this.subscriptionId;
	}
	public void setSubscriptionId(String subscriptionId) {
		this.subscriptionId = subscriptionId;
	}

}
