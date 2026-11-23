package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.member.benefitlink.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-11 13:44:11
 */
public class AlipayCommerceMedicalMemberBenefitlinkQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 4626674462493113542L;

	/** 
	 * 权益跳转链接
	 */
	@ApiField("link")
	private String link;

	public void setLink(String link) {
		this.link = link;
	}
	public String getLink( ) {
		return this.link;
	}

}
