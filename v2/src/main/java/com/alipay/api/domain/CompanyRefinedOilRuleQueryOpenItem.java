package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 查询成品油库存配置规则
 *
 * @author auto create
 * @since 1.0, 2026-11-16 13:37:03
 */
public class CompanyRefinedOilRuleQueryOpenItem extends AlipayObject {

	private static final long serialVersionUID = 5254561896893649933L;

	/**
	 * 每次批量下载的成品油库存数量，单位为升，取值100至100000的整数。
	 */
	@ApiField("batch_quantity_l")
	private String batchQuantityL;

	/**
	 * 税收分类名称，如汽油、柴油，不是92号、95号等商品名称。
	 */
	@ApiField("item_category_name")
	private String itemCategoryName;

	/**
	 * 19位完整成品油税收分类编码。
	 */
	@ApiField("item_tax_code")
	private String itemTaxCode;

	public String getBatchQuantityL() {
		return this.batchQuantityL;
	}
	public void setBatchQuantityL(String batchQuantityL) {
		this.batchQuantityL = batchQuantityL;
	}

	public String getItemCategoryName() {
		return this.itemCategoryName;
	}
	public void setItemCategoryName(String itemCategoryName) {
		this.itemCategoryName = itemCategoryName;
	}

	public String getItemTaxCode() {
		return this.itemTaxCode;
	}
	public void setItemTaxCode(String itemTaxCode) {
		this.itemTaxCode = itemTaxCode;
	}

}
