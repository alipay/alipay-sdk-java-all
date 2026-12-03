package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 充值金抵扣详情
 *
 * @author auto create
 * @since 1.0, 2026-11-12 15:02:01
 */
public class TopUpPointAssetInfo extends AlipayObject {

	private static final long serialVersionUID = 1716173411612293752L;

	/**
	 * 充值金可抵扣金额，单位是元。
	 */
	@ApiField("amount")
	private String amount;

	/**
	 * 前置咨询唯一
	 */
	@ApiField("pre_consult_id")
	private String preConsultId;

	/**
	 * 可用充值金个数,单位是个数。
	 */
	@ApiField("top_up_point_amount")
	private Long topUpPointAmount;

	public String getAmount() {
		return this.amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getPreConsultId() {
		return this.preConsultId;
	}
	public void setPreConsultId(String preConsultId) {
		this.preConsultId = preConsultId;
	}

	public Long getTopUpPointAmount() {
		return this.topUpPointAmount;
	}
	public void setTopUpPointAmount(Long topUpPointAmount) {
		this.topUpPointAmount = topUpPointAmount;
	}

}
