package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 企业银行出资开通状态查询
 *
 * @author auto create
 * @since 1.0, 2026-11-23 18:54:26
 */
public class AlipayCommerceEcRecyclinginvoiceDepositaccountQueryModel extends AlipayObject {

	private static final long serialVersionUID = 7337933449114317766L;

	/**
	 * 企业纳税人识别号，15～20 位
	 */
	@ApiField("tax_no")
	private String taxNo;

	public String getTaxNo() {
		return this.taxNo;
	}
	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
	}

}
