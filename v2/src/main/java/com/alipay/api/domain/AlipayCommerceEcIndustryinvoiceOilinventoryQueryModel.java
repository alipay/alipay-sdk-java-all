package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 成品油库存查询
 *
 * @author auto create
 * @since 1.0, 2026-11-16 13:46:19
 */
public class AlipayCommerceEcIndustryinvoiceOilinventoryQueryModel extends AlipayObject {

	private static final long serialVersionUID = 2137698468385663198L;

	/**
	 * 成品油税收分类编码，支持最长19位税编前缀查询；不传时查询全部油品库存。
	 */
	@ApiField("item_tax_code")
	private String itemTaxCode;

	/**
	 * 已授权企业的纳税人识别号，须与网关授权商户对应
	 */
	@ApiField("tax_no")
	private String taxNo;

	public String getItemTaxCode() {
		return this.itemTaxCode;
	}
	public void setItemTaxCode(String itemTaxCode) {
		this.itemTaxCode = itemTaxCode;
	}

	public String getTaxNo() {
		return this.taxNo;
	}
	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
	}

}
