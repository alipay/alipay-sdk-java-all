package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.hdfbizbusconsult.executeordertriage.confirm response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-04 15:33:00
 */
public class AlipayCommerceMedicalHdfbizbusconsultExecuteordertriageConfirmResponse extends AlipayResponse {

	private static final long serialVersionUID = 4461581447288947712L;

	/** 
	 * 通过状态
	 */
	@ApiField("pass_status")
	private Boolean passStatus;

	public void setPassStatus(Boolean passStatus) {
		this.passStatus = passStatus;
	}
	public Boolean getPassStatus( ) {
		return this.passStatus;
	}

}
