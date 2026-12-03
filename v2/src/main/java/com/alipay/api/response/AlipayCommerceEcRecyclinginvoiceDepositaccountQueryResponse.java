package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.ec.recyclinginvoice.depositaccount.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-23 18:58:01
 */
public class AlipayCommerceEcRecyclinginvoiceDepositaccountQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 1134485126457331372L;

	/** 
	 * INIT：当前未开通；`SUCCESS`：当前已开通。表示账户当前状态。
	 */
	@ApiField("open_status")
	private String openStatus;

	public void setOpenStatus(String openStatus) {
		this.openStatus = openStatus;
	}
	public String getOpenStatus( ) {
		return this.openStatus;
	}

}
