package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.transport.promo.tasklist.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-03 11:52:52
 */
public class AlipayCommerceTransportPromoTasklistQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 6199259686231286821L;

	/** 
	 * 奖品名称
	 */
	@ApiField("prize")
	private String prize;

	/** 
	 * 奖品价格单位分
	 */
	@ApiField("prize_price")
	private String prizePrice;

	public void setPrize(String prize) {
		this.prize = prize;
	}
	public String getPrize( ) {
		return this.prize;
	}

	public void setPrizePrice(String prizePrice) {
		this.prizePrice = prizePrice;
	}
	public String getPrizePrice( ) {
		return this.prizePrice;
	}

}
