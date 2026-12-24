package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.hdfbizbusconsult.executeordertriage.refuse response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-09 13:53:03
 */
public class AlipayCommerceMedicalHdfbizbusconsultExecuteordertriageRefuseResponse extends AlipayResponse {

	private static final long serialVersionUID = 8541578669728318734L;

	/** 
	 * 分诊拒绝状态
	 */
	@ApiField("triage_status")
	private Boolean triageStatus;

	public void setTriageStatus(Boolean triageStatus) {
		this.triageStatus = triageStatus;
	}
	public Boolean getTriageStatus( ) {
		return this.triageStatus;
	}

}
