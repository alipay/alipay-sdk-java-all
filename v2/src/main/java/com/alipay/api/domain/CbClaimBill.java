package com.alipay.api.domain;

import java.util.Date;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 理赔款账单列表
 *
 * @author auto create
 * @since 1.0, 2026-10-29 20:49:59
 */
public class CbClaimBill extends AlipayObject {

	private static final long serialVersionUID = 7729799136519856632L;

	/**
	 * 单位：元，保留俩位小数
	 */
	@ApiField("claim_amount")
	private String claimAmount;

	/**
	 * TPA理赔单号
	 */
	@ApiField("claim_no")
	private String claimNo;

	/**
	 * 保司类型
	 */
	@ApiField("company_type")
	private String companyType;

	/**
	 * 用于标记支付宝用户在应用下的唯一标识
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 付款人账户类型
	 */
	@ApiField("payer_account_type")
	private String payerAccountType;

	/**
	 * 交易币种
	 */
	@ApiField("transaction_currency")
	private String transactionCurrency;

	/**
	 * 交易入账编号
	 */
	@ApiField("transaction_id")
	private String transactionId;

	/**
	 * 交易入帐时间
	 */
	@ApiField("transaction_time")
	private Date transactionTime;

	/**
	 * 支付宝用户的userId。
	 */
	@ApiField("user_id")
	private String userId;

	public String getClaimAmount() {
		return this.claimAmount;
	}
	public void setClaimAmount(String claimAmount) {
		this.claimAmount = claimAmount;
	}

	public String getClaimNo() {
		return this.claimNo;
	}
	public void setClaimNo(String claimNo) {
		this.claimNo = claimNo;
	}

	public String getCompanyType() {
		return this.companyType;
	}
	public void setCompanyType(String companyType) {
		this.companyType = companyType;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getPayerAccountType() {
		return this.payerAccountType;
	}
	public void setPayerAccountType(String payerAccountType) {
		this.payerAccountType = payerAccountType;
	}

	public String getTransactionCurrency() {
		return this.transactionCurrency;
	}
	public void setTransactionCurrency(String transactionCurrency) {
		this.transactionCurrency = transactionCurrency;
	}

	public String getTransactionId() {
		return this.transactionId;
	}
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public Date getTransactionTime() {
		return this.transactionTime;
	}
	public void setTransactionTime(Date transactionTime) {
		this.transactionTime = transactionTime;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
