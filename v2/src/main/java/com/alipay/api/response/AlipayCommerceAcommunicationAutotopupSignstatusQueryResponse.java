package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.acommunication.autotopup.signstatus.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-23 14:48:01
 */
public class AlipayCommerceAcommunicationAutotopupSignstatusQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 3776893172212227865L;

	/** 
	 * 签约状态
	 */
	@ApiField("sign_status")
	private String signStatus;

	public void setSignStatus(String signStatus) {
		this.signStatus = signStatus;
	}
	public String getSignStatus( ) {
		return this.signStatus;
	}

}
