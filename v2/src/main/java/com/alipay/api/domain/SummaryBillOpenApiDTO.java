package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 汇总账单信息openapi
 *
 * @author auto create
 * @since 1.0, 2026-11-06 17:18:22
 */
public class SummaryBillOpenApiDTO extends AlipayObject {

	private static final long serialVersionUID = 8678355183538549771L;

	/**
	 * 调账金额
	 */
	@ApiField("adjust_amount")
	private MultiCurrencyMoneyOpenApi adjustAmount;

	/**
	 * 账单金额
	 */
	@ApiField("bill_amount")
	private MultiCurrencyMoneyOpenApi billAmount;

	/**
	 * 账单月份
	 */
	@ApiField("bill_month")
	private String billMonth;

	/**
	 * 账单编码
	 */
	@ApiField("bill_no")
	private String billNo;

	/**
	 * UNCHECKED("unchecked", "未出账"),
PARTIAL_CHECK("partial_checked","部分出账"),
CHECKED("checked", "已出账"),
CONFIRMED("confirmed", "账单已确认");
	 */
	@ApiField("bill_status")
	private String billStatus;

	/**
	 * 业财身份编码
	 */
	@ApiField("biz_pd_code")
	private String bizPdCode;

	/**
	 * 资金结算时点
	 */
	@ApiField("fund_settle_time")
	private String fundSettleTime;

	/**
	 * 机构OU
	 */
	@ApiField("inst_id")
	private String instId;

	/**
	 * 已开票金额
	 */
	@ApiField("invoiced_amt")
	private MultiCurrencyMoneyOpenApi invoicedAmt;

	/**
	 * 开票中金额
	 */
	@ApiField("invoicing_amt")
	private MultiCurrencyMoneyOpenApi invoicingAmt;

	/**
	 * 收款方pid
	 */
	@ApiField("payee_ip_role_id")
	private String payeeIpRoleId;

	/**
	 * 真实账单金额 = 账单金额 + 调账金额
	 */
	@ApiField("real_bill_amount")
	private MultiCurrencyMoneyOpenApi realBillAmount;

	/**
	 * 结算对象pid
	 */
	@ApiField("settle_ip_role_id")
	private String settleIpRoleId;

	/**
	 * 结算状态 code
部分核销 partial_settled、未核销 none_settled、已核销 complelte_settled
	 */
	@ApiField("settle_status")
	private String settleStatus;

	/**
	 * 结算时间类型
real、delayed
	 */
	@ApiField("settle_time_type")
	private String settleTimeType;

	/**
	 * 已结算金额
	 */
	@ApiField("settled_amount")
	private MultiCurrencyMoneyOpenApi settledAmount;

	/**
	 * 调用者系统名称
	 */
	@ApiField("source")
	private String source;

	/**
	 * 汇总维度1
	 */
	@ApiField("summary_dmsn_1")
	private String summaryDmsn1;

	/**
	 * 汇总维度2
	 */
	@ApiField("summary_dmsn_2")
	private String summaryDmsn2;

	/**
	 * 汇总维度3
	 */
	@ApiField("summary_dmsn_3")
	private String summaryDmsn3;

	/**
	 * 汇总维度4
	 */
	@ApiField("summary_dmsn_4")
	private String summaryDmsn4;

	/**
	 * 汇总维度5
	 */
	@ApiField("summary_dmsn_5")
	private String summaryDmsn5;

	/**
	 * 汇总维度6
	 */
	@ApiField("summary_dmsn_6")
	private String summaryDmsn6;

	/**
	 * 汇总维度7
	 */
	@ApiField("summary_dmsn_7")
	private String summaryDmsn7;

	/**
	 * 税率：0.06000000
	 */
	@ApiField("tax_rate")
	private String taxRate;

	/**
	 * 未回票金额
	 */
	@ApiField("un_invoice_amt")
	private MultiCurrencyMoneyOpenApi unInvoiceAmt;

	public MultiCurrencyMoneyOpenApi getAdjustAmount() {
		return this.adjustAmount;
	}
	public void setAdjustAmount(MultiCurrencyMoneyOpenApi adjustAmount) {
		this.adjustAmount = adjustAmount;
	}

	public MultiCurrencyMoneyOpenApi getBillAmount() {
		return this.billAmount;
	}
	public void setBillAmount(MultiCurrencyMoneyOpenApi billAmount) {
		this.billAmount = billAmount;
	}

	public String getBillMonth() {
		return this.billMonth;
	}
	public void setBillMonth(String billMonth) {
		this.billMonth = billMonth;
	}

	public String getBillNo() {
		return this.billNo;
	}
	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}

	public String getBillStatus() {
		return this.billStatus;
	}
	public void setBillStatus(String billStatus) {
		this.billStatus = billStatus;
	}

	public String getBizPdCode() {
		return this.bizPdCode;
	}
	public void setBizPdCode(String bizPdCode) {
		this.bizPdCode = bizPdCode;
	}

	public String getFundSettleTime() {
		return this.fundSettleTime;
	}
	public void setFundSettleTime(String fundSettleTime) {
		this.fundSettleTime = fundSettleTime;
	}

	public String getInstId() {
		return this.instId;
	}
	public void setInstId(String instId) {
		this.instId = instId;
	}

	public MultiCurrencyMoneyOpenApi getInvoicedAmt() {
		return this.invoicedAmt;
	}
	public void setInvoicedAmt(MultiCurrencyMoneyOpenApi invoicedAmt) {
		this.invoicedAmt = invoicedAmt;
	}

	public MultiCurrencyMoneyOpenApi getInvoicingAmt() {
		return this.invoicingAmt;
	}
	public void setInvoicingAmt(MultiCurrencyMoneyOpenApi invoicingAmt) {
		this.invoicingAmt = invoicingAmt;
	}

	public String getPayeeIpRoleId() {
		return this.payeeIpRoleId;
	}
	public void setPayeeIpRoleId(String payeeIpRoleId) {
		this.payeeIpRoleId = payeeIpRoleId;
	}

	public MultiCurrencyMoneyOpenApi getRealBillAmount() {
		return this.realBillAmount;
	}
	public void setRealBillAmount(MultiCurrencyMoneyOpenApi realBillAmount) {
		this.realBillAmount = realBillAmount;
	}

	public String getSettleIpRoleId() {
		return this.settleIpRoleId;
	}
	public void setSettleIpRoleId(String settleIpRoleId) {
		this.settleIpRoleId = settleIpRoleId;
	}

	public String getSettleStatus() {
		return this.settleStatus;
	}
	public void setSettleStatus(String settleStatus) {
		this.settleStatus = settleStatus;
	}

	public String getSettleTimeType() {
		return this.settleTimeType;
	}
	public void setSettleTimeType(String settleTimeType) {
		this.settleTimeType = settleTimeType;
	}

	public MultiCurrencyMoneyOpenApi getSettledAmount() {
		return this.settledAmount;
	}
	public void setSettledAmount(MultiCurrencyMoneyOpenApi settledAmount) {
		this.settledAmount = settledAmount;
	}

	public String getSource() {
		return this.source;
	}
	public void setSource(String source) {
		this.source = source;
	}

	public String getSummaryDmsn1() {
		return this.summaryDmsn1;
	}
	public void setSummaryDmsn1(String summaryDmsn1) {
		this.summaryDmsn1 = summaryDmsn1;
	}

	public String getSummaryDmsn2() {
		return this.summaryDmsn2;
	}
	public void setSummaryDmsn2(String summaryDmsn2) {
		this.summaryDmsn2 = summaryDmsn2;
	}

	public String getSummaryDmsn3() {
		return this.summaryDmsn3;
	}
	public void setSummaryDmsn3(String summaryDmsn3) {
		this.summaryDmsn3 = summaryDmsn3;
	}

	public String getSummaryDmsn4() {
		return this.summaryDmsn4;
	}
	public void setSummaryDmsn4(String summaryDmsn4) {
		this.summaryDmsn4 = summaryDmsn4;
	}

	public String getSummaryDmsn5() {
		return this.summaryDmsn5;
	}
	public void setSummaryDmsn5(String summaryDmsn5) {
		this.summaryDmsn5 = summaryDmsn5;
	}

	public String getSummaryDmsn6() {
		return this.summaryDmsn6;
	}
	public void setSummaryDmsn6(String summaryDmsn6) {
		this.summaryDmsn6 = summaryDmsn6;
	}

	public String getSummaryDmsn7() {
		return this.summaryDmsn7;
	}
	public void setSummaryDmsn7(String summaryDmsn7) {
		this.summaryDmsn7 = summaryDmsn7;
	}

	public String getTaxRate() {
		return this.taxRate;
	}
	public void setTaxRate(String taxRate) {
		this.taxRate = taxRate;
	}

	public MultiCurrencyMoneyOpenApi getUnInvoiceAmt() {
		return this.unInvoiceAmt;
	}
	public void setUnInvoiceAmt(MultiCurrencyMoneyOpenApi unInvoiceAmt) {
		this.unInvoiceAmt = unInvoiceAmt;
	}

}
