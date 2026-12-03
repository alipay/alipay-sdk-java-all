package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.trade.credit.agreement.sign response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-26 17:08:00
 */
public class AlipayTradeCreditAgreementSignResponse extends AlipayResponse {

	private static final long serialVersionUID = 8856646895725293743L;

	/** 
	 * 支付宝建档地址
	 */
	@ApiField("schema")
	private String schema;

	public void setSchema(String schema) {
		this.schema = schema;
	}
	public String getSchema( ) {
		return this.schema;
	}

}
