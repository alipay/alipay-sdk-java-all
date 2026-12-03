package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 成品油规则保存请求及响应明细，包含完整税编和批量下载量，新增和修改共用，不接收配置ID。
 *
 * @author auto create
 * @since 1.0, 2026-11-16 13:45:35
 */
public class CompanyRefinedOilRuleItem extends AlipayObject {

	private static final long serialVersionUID = 4763527211464182459L;

	/**
	 * 批量下载量，单位为升。取值为100至100000的整数，以字符串传递。
	 */
	@ApiField("batch_quantity_l")
	private String batchQuantityL;

	/**
	 * 完整19位数字税收分类编码，须为系统支持的成品油税编；同一次保存请求中不能重复。
	 */
	@ApiField("item_tax_code")
	private String itemTaxCode;

	public String getBatchQuantityL() {
		return this.batchQuantityL;
	}
	public void setBatchQuantityL(String batchQuantityL) {
		this.batchQuantityL = batchQuantityL;
	}

	public String getItemTaxCode() {
		return this.itemTaxCode;
	}
	public void setItemTaxCode(String itemTaxCode) {
		this.itemTaxCode = itemTaxCode;
	}

}
