package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.trade.pre.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-25 16:09:00
 */
public class AlipayTradePreQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 1812237551341674238L;

	/** 
	 * 卖家账号类型，1:单位、2:个人。
	 */
	@ApiField("seller_type")
	private String sellerType;

	public void setSellerType(String sellerType) {
		this.sellerType = sellerType;
	}
	public String getSellerType( ) {
		return this.sellerType;
	}

}
