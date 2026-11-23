package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.retail.cashbackplan.sync response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-06 16:57:59
 */
public class AlipayCommerceRetailCashbackplanSyncResponse extends AlipayResponse {

	private static final long serialVersionUID = 8216369286653433196L;

	/** 
	 * 分众侧投放计划ID
	 */
	@ApiField("delivery_plan_id")
	private String deliveryPlanId;

	public void setDeliveryPlanId(String deliveryPlanId) {
		this.deliveryPlanId = deliveryPlanId;
	}
	public String getDeliveryPlanId( ) {
		return this.deliveryPlanId;
	}

}
