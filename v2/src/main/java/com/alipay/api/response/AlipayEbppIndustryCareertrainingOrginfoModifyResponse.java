package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.ebpp.industry.careertraining.orginfo.modify response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-19 16:28:13
 */
public class AlipayEbppIndustryCareertrainingOrginfoModifyResponse extends AlipayResponse {

	private static final long serialVersionUID = 7429428566694399766L;

	/** 
	 * 机构编码
	 */
	@ApiField("org_code")
	private String orgCode;

	public void setOrgCode(String orgCode) {
		this.orgCode = orgCode;
	}
	public String getOrgCode( ) {
		return this.orgCode;
	}

}
