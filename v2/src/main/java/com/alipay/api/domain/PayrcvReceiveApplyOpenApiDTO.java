package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 收款申请单OpenApi返回DTO
 *
 * @author auto create
 * @since 1.0, 2026-11-06 14:24:03
 */
public class PayrcvReceiveApplyOpenApiDTO extends AlipayObject {

	private static final long serialVersionUID = 8628168915965638492L;

	/**
	 * 申请单金额
	 */
	@ApiField("apply_amount")
	private MultiCurrencyMoneyOpenApi applyAmount;

	/**
	 * 申请单ID
	 */
	@ApiField("apply_id")
	private String applyId;

	/**
	 * 合约号
	 */
	@ApiField("arrangement_no")
	private String arrangementNo;

	/**
	 * 币种
	 */
	@ApiField("ccy_code")
	private String ccyCode;

	/**
	 * 创建时间 yyyymmdd
	 */
	@ApiField("gmt_create")
	private String gmtCreate;

	/**
	 * ou编码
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
	 * 销售产品码
	 */
	@ApiField("sales_product_code")
	private String salesProductCode;

	/**
	 * 产品名称
	 */
	@ApiField("sales_product_name")
	private String salesProductName;

	/**
	 * 商户pid
	 */
	@ApiField("settle_ip_role_id")
	private String settleIpRoleId;

	/**
	 * 商户pid名称
	 */
	@ApiField("settle_ip_role_name")
	private String settleIpRoleName;

	/**
	 * 税率，小数形式：0.060000000 ，表示百6的税率
	 */
	@ApiField("tax_rate")
	private String taxRate;

	/**
	 * 可开票金额
	 */
	@ApiField("un_invoice_amt")
	private MultiCurrencyMoneyOpenApi unInvoiceAmt;

	/**
	 * 使用规则
	 */
	@ApiField("use_rule")
	private String useRule;

	public MultiCurrencyMoneyOpenApi getApplyAmount() {
		return this.applyAmount;
	}
	public void setApplyAmount(MultiCurrencyMoneyOpenApi applyAmount) {
		this.applyAmount = applyAmount;
	}

	public String getApplyId() {
		return this.applyId;
	}
	public void setApplyId(String applyId) {
		this.applyId = applyId;
	}

	public String getArrangementNo() {
		return this.arrangementNo;
	}
	public void setArrangementNo(String arrangementNo) {
		this.arrangementNo = arrangementNo;
	}

	public String getCcyCode() {
		return this.ccyCode;
	}
	public void setCcyCode(String ccyCode) {
		this.ccyCode = ccyCode;
	}

	public String getGmtCreate() {
		return this.gmtCreate;
	}
	public void setGmtCreate(String gmtCreate) {
		this.gmtCreate = gmtCreate;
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

	public String getSalesProductCode() {
		return this.salesProductCode;
	}
	public void setSalesProductCode(String salesProductCode) {
		this.salesProductCode = salesProductCode;
	}

	public String getSalesProductName() {
		return this.salesProductName;
	}
	public void setSalesProductName(String salesProductName) {
		this.salesProductName = salesProductName;
	}

	public String getSettleIpRoleId() {
		return this.settleIpRoleId;
	}
	public void setSettleIpRoleId(String settleIpRoleId) {
		this.settleIpRoleId = settleIpRoleId;
	}

	public String getSettleIpRoleName() {
		return this.settleIpRoleName;
	}
	public void setSettleIpRoleName(String settleIpRoleName) {
		this.settleIpRoleName = settleIpRoleName;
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

	public String getUseRule() {
		return this.useRule;
	}
	public void setUseRule(String useRule) {
		this.useRule = useRule;
	}

}
