package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.ebpp.industry.careertraining.shopinfo.modify response.
 * 
 * @author auto create
 * @since 1.0, 2026-09-16 14:37:54
 */
public class AlipayEbppIndustryCareertrainingShopinfoModifyResponse extends AlipayResponse {

	private static final long serialVersionUID = 1474132461867843864L;

	/** 
	 * 门店id
	 */
	@ApiField("shop_id")
	private String shopId;

	public void setShopId(String shopId) {
		this.shopId = shopId;
	}
	public String getShopId( ) {
		return this.shopId;
	}

}
