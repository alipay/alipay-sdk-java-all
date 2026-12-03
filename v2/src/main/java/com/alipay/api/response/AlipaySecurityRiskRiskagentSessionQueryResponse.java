package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.security.risk.riskagent.session.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-04 17:02:40
 */
public class AlipaySecurityRiskRiskagentSessionQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 1656169931792668937L;

	/** 
	 * 查询终态报告全文;
	 */
	@ApiField("result_data")
	private String resultData;

	public void setResultData(String resultData) {
		this.resultData = resultData;
	}
	public String getResultData( ) {
		return this.resultData;
	}

}
