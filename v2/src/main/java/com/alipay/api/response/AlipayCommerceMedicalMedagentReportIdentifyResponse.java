package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.ReportResult;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.medagent.report.identify response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-16 17:14:37
 */
public class AlipayCommerceMedicalMedagentReportIdentifyResponse extends AlipayResponse {

	private static final long serialVersionUID = 3763746946164163555L;

	/** 
	 * 报告识别结果
	 */
	@ApiField("data")
	private ReportResult data;

	public void setData(ReportResult data) {
		this.data = data;
	}
	public ReportResult getData( ) {
		return this.data;
	}

}
