package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 成品油库存退回
 *
 * @author auto create
 * @since 1.0, 2026-11-16 13:46:11
 */
public class AlipayCommerceEcIndustryinvoiceOilinventoryReturnModel extends AlipayObject {

	private static final long serialVersionUID = 1385277747116493796L;

	/**
	 * 19位完整成品油税收分类编码
	 */
	@ApiField("item_tax_code")
	private String itemTaxCode;

	/**
	 * 指定退回的成品油库存数量，单位为升，须为大于0的数字
	 */
	@ApiField("quantity_l")
	private String quantityL;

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

	public String getQuantityL() {
		return this.quantityL;
	}
	public void setQuantityL(String quantityL) {
		this.quantityL = quantityL;
	}

	public String getTaxNo() {
		return this.taxNo;
	}
	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
	}

}
