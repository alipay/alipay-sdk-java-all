package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.offline.marketing.gapcatering.threshold.consult response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-14 11:28:06
 */
public class AlipayOfflineMarketingGapcateringThresholdConsultResponse extends AlipayResponse {

	private static final long serialVersionUID = 8344435387528949957L;

	/** 
	 * 券金额，单位：元
	 */
	@ApiField("amount")
	private String amount;

	/** 
	 * 发奖id,领奖接口时需要透传
	 */
	@ApiField("send_order_id")
	private String sendOrderId;

	public void setAmount(String amount) {
		this.amount = amount;
	}
	public String getAmount( ) {
		return this.amount;
	}

	public void setSendOrderId(String sendOrderId) {
		this.sendOrderId = sendOrderId;
	}
	public String getSendOrderId( ) {
		return this.sendOrderId;
	}

}
