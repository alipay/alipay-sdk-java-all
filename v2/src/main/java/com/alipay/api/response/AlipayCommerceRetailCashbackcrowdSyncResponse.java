package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.retail.cashbackcrowd.sync response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-06 16:55:49
 */
public class AlipayCommerceRetailCashbackcrowdSyncResponse extends AlipayResponse {

	private static final long serialVersionUID = 7184573343715888225L;

	/** 
	 * 已接受
	 */
	@ApiField("accepted")
	private Boolean accepted;

	public void setAccepted(Boolean accepted) {
		this.accepted = accepted;
	}
	public Boolean getAccepted( ) {
		return this.accepted;
	}

}
