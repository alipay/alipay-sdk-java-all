package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.insurance.advancepay.sync response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-09 20:27:56
 */
public class AlipayCommerceMedicalInsuranceAdvancepaySyncResponse extends AlipayResponse {

	private static final long serialVersionUID = 1898182767163669224L;

	/** 
	 * 蚂蚁垫付申请号
	 */
	@ApiField("ant_apply_no")
	private String antApplyNo;

	/** 
	 * 同步返回值
	 */
	@ApiField("data")
	private Boolean data;

	public void setAntApplyNo(String antApplyNo) {
		this.antApplyNo = antApplyNo;
	}
	public String getAntApplyNo( ) {
		return this.antApplyNo;
	}

	public void setData(Boolean data) {
		this.data = data;
	}
	public Boolean getData( ) {
		return this.data;
	}

}
