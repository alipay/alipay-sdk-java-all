package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 因公付大字段
 *
 * @author auto create
 * @since 1.0, 2026-12-16 15:18:04
 */
public class EcEnterprisePayInfo extends AlipayObject {

	private static final long serialVersionUID = 4545172333661186659L;

	/**
	 * 三方小程序appId
	 */
	@ApiField("isv_app_id")
	private String isvAppId;

	/**
	 * 外部业务号
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	/**
	 * 付款事由ID，通过此字段可做到精确对账
	 */
	@ApiField("payment_id")
	private String paymentId;

	/**
	 * 费控规则id，当需要指定费控规则id消费时可传入此字段
	 */
	@ApiField("rule_group_id")
	private String ruleGroupId;

	public String getIsvAppId() {
		return this.isvAppId;
	}
	public void setIsvAppId(String isvAppId) {
		this.isvAppId = isvAppId;
	}

	public String getOutBizNo() {
		return this.outBizNo;
	}
	public void setOutBizNo(String outBizNo) {
		this.outBizNo = outBizNo;
	}

	public String getPaymentId() {
		return this.paymentId;
	}
	public void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}

	public String getRuleGroupId() {
		return this.ruleGroupId;
	}
	public void setRuleGroupId(String ruleGroupId) {
		this.ruleGroupId = ruleGroupId;
	}

}
