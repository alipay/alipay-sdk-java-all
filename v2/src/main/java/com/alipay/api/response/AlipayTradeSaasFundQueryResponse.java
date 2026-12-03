package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.SaasFundAccountInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.trade.saas.fund.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-09 11:38:01
 */
public class AlipayTradeSaasFundQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 3881216531554146255L;

	/** 
	 * 真实入金金额，单位为元，最多保留两位小数。
	 */
	@ApiField("amount")
	private String amount;

	/** 
	 * 已成功认款金额，人民币元字符串；未成功及处理中金额不计入，未成功时为0.00。
	 */
	@ApiField("claim_amount")
	private String claimAmount;

	/** 
	 * 资金币种。固定为CNY。
	 */
	@ApiField("currency")
	private String currency;

	/** 
	 * 资金流水所属的SaaS客户ID。
	 */
	@ApiField("customer_id")
	private String customerId;

	/** 
	 * SaaS原入金资金流水号。是否允许认款以当前状态及服务端准入校验为准。
	 */
	@ApiField("fund_no")
	private String fundNo;

	/** 
	 * 入金资金流水当前状态。WAIT_CLAIM表示待认款；CLAIM_PROCESSING表示认款处理中；REFUND_PROCESSING表示退款处理中；CLAIMED表示已认款；REFUNDED表示已退款。
	 */
	@ApiField("fund_status")
	private String fundStatus;

	/** 
	 * 成功认款关联的SaaS订单号。仅已认款CLAIMED且关联可恢复时返回；等待、处理中及无订单全额退款不返回。订单后续退款不改变原认款关联。
	 */
	@ApiField("order_no")
	private String orderNo;

	/** 
	 * 收款方账户信息。
	 */
	@ApiField("payee_account_info")
	private SaasFundAccountInfo payeeAccountInfo;

	/** 
	 * 付款方账户信息。有任一账户信息时返回，仅返回有值的子字段；全部缺失时不返回对象。
	 */
	@ApiField("payer_account_info")
	private SaasFundAccountInfo payerAccountInfo;

	/** 
	 * 原入金已成功退回的金额，人民币元字符串；包括认款差额退款和拒绝/到期全额退款，处理中不计入。不包含认款后普通订单本金退款。
	 */
	@ApiField("refund_amount")
	private String refundAmount;

	/** 
	 * 成功认款关联的渠道交易号。仅已认款CLAIMED且关联可恢复时返回；等待、处理中及无订单全额退款不返回。订单后续退款不改变原认款关联。
	 */
	@ApiField("trade_no")
	private String tradeNo;

	public void setAmount(String amount) {
		this.amount = amount;
	}
	public String getAmount( ) {
		return this.amount;
	}

	public void setClaimAmount(String claimAmount) {
		this.claimAmount = claimAmount;
	}
	public String getClaimAmount( ) {
		return this.claimAmount;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getCurrency( ) {
		return this.currency;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public String getCustomerId( ) {
		return this.customerId;
	}

	public void setFundNo(String fundNo) {
		this.fundNo = fundNo;
	}
	public String getFundNo( ) {
		return this.fundNo;
	}

	public void setFundStatus(String fundStatus) {
		this.fundStatus = fundStatus;
	}
	public String getFundStatus( ) {
		return this.fundStatus;
	}

	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}
	public String getOrderNo( ) {
		return this.orderNo;
	}

	public void setPayeeAccountInfo(SaasFundAccountInfo payeeAccountInfo) {
		this.payeeAccountInfo = payeeAccountInfo;
	}
	public SaasFundAccountInfo getPayeeAccountInfo( ) {
		return this.payeeAccountInfo;
	}

	public void setPayerAccountInfo(SaasFundAccountInfo payerAccountInfo) {
		this.payerAccountInfo = payerAccountInfo;
	}
	public SaasFundAccountInfo getPayerAccountInfo( ) {
		return this.payerAccountInfo;
	}

	public void setRefundAmount(String refundAmount) {
		this.refundAmount = refundAmount;
	}
	public String getRefundAmount( ) {
		return this.refundAmount;
	}

	public void setTradeNo(String tradeNo) {
		this.tradeNo = tradeNo;
	}
	public String getTradeNo( ) {
		return this.tradeNo;
	}

}
