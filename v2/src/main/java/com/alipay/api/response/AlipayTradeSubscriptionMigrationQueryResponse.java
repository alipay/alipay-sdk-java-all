package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.trade.subscription.migration.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-10-29 15:42:56
 */
public class AlipayTradeSubscriptionMigrationQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 6438424922723114292L;

	/** 
	 * 迁移状态，迁移成功返回MIGRATED，失败返回FAILED，失败后支持发起迁移重试。
	 */
	@ApiField("status")
	private String status;

	/** 
	 * 支付宝订阅id，用于标识本次迁移成功后生效的订阅，可用于查询订阅详情。
	 */
	@ApiField("subscription_id")
	private String subscriptionId;

	public void setStatus(String status) {
		this.status = status;
	}
	public String getStatus( ) {
		return this.status;
	}

	public void setSubscriptionId(String subscriptionId) {
		this.subscriptionId = subscriptionId;
	}
	public String getSubscriptionId( ) {
		return this.subscriptionId;
	}

}
