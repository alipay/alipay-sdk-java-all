package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.logistics.expressman.walletrange.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-09 15:02:59
 */
public class AlipayCommerceLogisticsExpressmanWalletrangeQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 6779677517399816651L;

	/** 
	 * 用于余额所属档位
	 */
	@ApiField("range_level")
	private String rangeLevel;

	public void setRangeLevel(String rangeLevel) {
		this.rangeLevel = rangeLevel;
	}
	public String getRangeLevel( ) {
		return this.rangeLevel;
	}

}
