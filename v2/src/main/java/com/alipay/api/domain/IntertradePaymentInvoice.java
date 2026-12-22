package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-10 20:18:03
 */
public class IntertradePaymentInvoice extends AlipayObject {

	private static final long serialVersionUID = 3174672895753118976L;

	/**
	 * 发票票面金额，单位为票面币种最小单位。
	 */
	@ApiField("face_amount_cent")
	private Long faceAmountCent;

	/**
	 * 票面金额对应的海图数字币种码。
	 */
	@ApiField("face_currency")
	private String faceCurrency;

	/**
	 * 该汇总账单关联的发票标识。
	 */
	@ApiField("invoice_id")
	private String invoiceId;

	/**
	 * 本张发票与当前汇总账单关联的金额，单位为关联币种最小单位。
	 */
	@ApiField("related_amount_cent")
	private Long relatedAmountCent;

	/**
	 * 关联金额对应的海图数字币种码。
	 */
	@ApiField("related_currency")
	private String relatedCurrency;

	public Long getFaceAmountCent() {
		return this.faceAmountCent;
	}
	public void setFaceAmountCent(Long faceAmountCent) {
		this.faceAmountCent = faceAmountCent;
	}

	public String getFaceCurrency() {
		return this.faceCurrency;
	}
	public void setFaceCurrency(String faceCurrency) {
		this.faceCurrency = faceCurrency;
	}

	public String getInvoiceId() {
		return this.invoiceId;
	}
	public void setInvoiceId(String invoiceId) {
		this.invoiceId = invoiceId;
	}

	public Long getRelatedAmountCent() {
		return this.relatedAmountCent;
	}
	public void setRelatedAmountCent(Long relatedAmountCent) {
		this.relatedAmountCent = relatedAmountCent;
	}

	public String getRelatedCurrency() {
		return this.relatedCurrency;
	}
	public void setRelatedCurrency(String relatedCurrency) {
		this.relatedCurrency = relatedCurrency;
	}

}
