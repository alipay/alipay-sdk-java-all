package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.ShopPoolRuleShopDetail;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.ec.shoppool.ruleshop.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-17 14:28:03
 */
public class AlipayCommerceEcShoppoolRuleshopQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 2441168737526112586L;

	/** 
	 * 返回符合费控使用规则及查询条件的门店列表。默认最多 200 条。无匹配门店时返回空数组。
	 */
	@ApiListField("shop_info_list")
	@ApiField("shop_pool_rule_shop_detail")
	private List<ShopPoolRuleShopDetail> shopInfoList;

	public void setShopInfoList(List<ShopPoolRuleShopDetail> shopInfoList) {
		this.shopInfoList = shopInfoList;
	}
	public List<ShopPoolRuleShopDetail> getShopInfoList( ) {
		return this.shopInfoList;
	}

}
