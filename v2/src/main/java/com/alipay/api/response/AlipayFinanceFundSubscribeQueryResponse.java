package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.HudMarketItem;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.finance.fund.subscribe.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-11 10:58:00
 */
public class AlipayFinanceFundSubscribeQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 2664968337494638194L;

	/** 
	 * 展示内容
	 */
	@ApiField("display_item")
	private HudMarketItem displayItem;

	public void setDisplayItem(HudMarketItem displayItem) {
		this.displayItem = displayItem;
	}
	public HudMarketItem getDisplayItem( ) {
		return this.displayItem;
	}

}
