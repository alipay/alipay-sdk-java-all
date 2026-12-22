package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 代缴税银行侧状态回调
 *
 * @author auto create
 * @since 1.0, 2026-12-22 13:58:18
 */
public class AlipayCommerceEcRecyclinginvoiceTaxCallbackModel extends AlipayObject {

	private static final long serialVersionUID = 6518357375994851922L;

	/**
	 * 银行代缴单号。
	 */
	@ApiField("bank_order_tax_id")
	private String bankOrderTaxId;

	/**
	 * 银行处理结果
	 */
	@ApiField("bank_tax_status")
	private String bankTaxStatus;

	/**
	 * 银行代缴失败码。
	 */
	@ApiField("fail_code")
	private String failCode;

	/**
	 * 银行代缴失败原因。
	 */
	@ApiField("fail_reason")
	private String failReason;

	/**
	 * 平台税单号。
	 */
	@ApiField("order_tax_id")
	private String orderTaxId;

	/**
	 * 银行代缴明确失败时是否可重试。
	 */
	@ApiField("retryable")
	private Boolean retryable;

	public String getBankOrderTaxId() {
		return this.bankOrderTaxId;
	}
	public void setBankOrderTaxId(String bankOrderTaxId) {
		this.bankOrderTaxId = bankOrderTaxId;
	}

	public String getBankTaxStatus() {
		return this.bankTaxStatus;
	}
	public void setBankTaxStatus(String bankTaxStatus) {
		this.bankTaxStatus = bankTaxStatus;
	}

	public String getFailCode() {
		return this.failCode;
	}
	public void setFailCode(String failCode) {
		this.failCode = failCode;
	}

	public String getFailReason() {
		return this.failReason;
	}
	public void setFailReason(String failReason) {
		this.failReason = failReason;
	}

	public String getOrderTaxId() {
		return this.orderTaxId;
	}
	public void setOrderTaxId(String orderTaxId) {
		this.orderTaxId = orderTaxId;
	}

	public Boolean getRetryable() {
		return this.retryable;
	}
	public void setRetryable(Boolean retryable) {
		this.retryable = retryable;
	}

}
