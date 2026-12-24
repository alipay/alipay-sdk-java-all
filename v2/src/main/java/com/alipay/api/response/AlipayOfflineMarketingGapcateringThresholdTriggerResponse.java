package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.offline.marketing.gapcatering.threshold.trigger response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-14 11:28:06
 */
public class AlipayOfflineMarketingGapcateringThresholdTriggerResponse extends AlipayResponse {

	private static final long serialVersionUID = 1898214761251972293L;

	/** 
	 * 券金额，单位：元
	 */
	@ApiField("amount")
	private String amount;

	/** 
	 * 门槛金额，单位:元
	 */
	@ApiField("threshold_amount")
	private String thresholdAmount;

	/** 
	 * 券id
	 */
	@ApiField("voucher_id")
	private String voucherId;

	public void setAmount(String amount) {
		this.amount = amount;
	}
	public String getAmount( ) {
		return this.amount;
	}

	public void setThresholdAmount(String thresholdAmount) {
		this.thresholdAmount = thresholdAmount;
	}
	public String getThresholdAmount( ) {
		return this.thresholdAmount;
	}

	public void setVoucherId(String voucherId) {
		this.voucherId = voucherId;
	}
	public String getVoucherId( ) {
		return this.voucherId;
	}

}
