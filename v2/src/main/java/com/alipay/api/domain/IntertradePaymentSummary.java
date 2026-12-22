package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-10 20:18:03
 */
public class IntertradePaymentSummary extends AlipayObject {

	private static final long serialVersionUID = 7663215356598961667L;

	/**
	 * null
	 */
	@ApiListField("invoices")
	@ApiField("intertrade_payment_invoice")
	private List<IntertradePaymentInvoice> invoices;

	/**
	 * 实际关联的计财汇总账单号。
	 */
	@ApiField("summary_bill_no")
	private String summaryBillNo;

	public List<IntertradePaymentInvoice> getInvoices() {
		return this.invoices;
	}
	public void setInvoices(List<IntertradePaymentInvoice> invoices) {
		this.invoices = invoices;
	}

	public String getSummaryBillNo() {
		return this.summaryBillNo;
	}
	public void setSummaryBillNo(String summaryBillNo) {
		this.summaryBillNo = summaryBillNo;
	}

}
