package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.CompanyRefinedOilInventoryItem;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.ec.industryinvoice.oilinventory.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-16 13:46:19
 */
public class AlipayCommerceEcIndustryinvoiceOilinventoryQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 2132394369627686733L;

	/** 
	 * 企业成品油库存列表，无数据时返回空数组
	 */
	@ApiListField("inventory_list")
	@ApiField("company_refined_oil_inventory_item")
	private List<CompanyRefinedOilInventoryItem> inventoryList;

	public void setInventoryList(List<CompanyRefinedOilInventoryItem> inventoryList) {
		this.inventoryList = inventoryList;
	}
	public List<CompanyRefinedOilInventoryItem> getInventoryList( ) {
		return this.inventoryList;
	}

}
