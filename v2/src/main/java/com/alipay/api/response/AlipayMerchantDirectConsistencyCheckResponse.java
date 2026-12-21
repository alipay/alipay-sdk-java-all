package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.merchant.direct.consistency.check response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-20 14:33:03
 */
public class AlipayMerchantDirectConsistencyCheckResponse extends AlipayResponse {

	private static final long serialVersionUID = 4271233448789982157L;

	/** 
	 * true 为核对结果一致，false 为不一致
	 */
	@ApiField("consistent")
	private Boolean consistent;

	public void setConsistent(Boolean consistent) {
		this.consistent = consistent;
	}
	public Boolean getConsistent( ) {
		return this.consistent;
	}

}
