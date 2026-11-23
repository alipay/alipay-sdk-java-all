package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.transport.payment.label.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-16 14:32:59
 */
public class AlipayCommerceTransportPaymentLabelQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 6427559163135553395L;

	/** 
	 * 是否命中该标签。true=命中;对 LOW_PAYMENT 即为低支付力人群;false=未命中(含查无标签/空 value/fail-safe 异常兜底)
	 */
	@ApiField("is_hit")
	private Boolean isHit;

	public void setIsHit(Boolean isHit) {
		this.isHit = isHit;
	}
	public Boolean getIsHit( ) {
		return this.isHit;
	}

}
