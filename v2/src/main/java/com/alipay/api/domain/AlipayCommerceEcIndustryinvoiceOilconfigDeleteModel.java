package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 成品油库存规则删除
 *
 * @author auto create
 * @since 1.0, 2026-11-16 13:46:02
 */
public class AlipayCommerceEcIndustryinvoiceOilconfigDeleteModel extends AlipayObject {

	private static final long serialVersionUID = 7796544157415465615L;

	/**
	 * 待删除规则对应的19位完整成品油税收分类编码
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
